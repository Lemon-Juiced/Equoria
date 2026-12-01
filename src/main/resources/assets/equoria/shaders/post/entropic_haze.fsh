#version 330
#extension GL_ARB_separate_shader_objects : require

#include <minecraft:globals.glsl>

// Entropic Haze: washes the screen in a purple and blue haze, drains some of its color and closes in the edges with a
// slowly breathing vignette. Nothing on screen moves, so it's harsh without being disorienting.

uniform sampler2D InSampler;

layout(location = 0) in vec2 texCoord;

layout(std140) uniform SamplerInfo {
    vec2 OutSize;
    vec2 InSize;
};

layout(std140) uniform HazeConfig {
    vec4 HazeColor;
    float Strength;
    float Vignette;
};

layout(location = 0) out vec4 fragColor;

void main() {
    vec3 color = texture(InSampler, texCoord).rgb;

    // Drain some color, then tint toward the haze by brightness so shadows turn violet and highlights turn lilac
    float luma = dot(color, vec3(0.299, 0.587, 0.114));
    vec3 drained = mix(color, vec3(luma), 0.35);
    vec3 tinted = mix(drained, HazeColor.rgb * (0.35 + luma), Strength);

    // GameTime goes 0 to 1 over a 20 minute day; whole cycles per day keep it smooth when it wraps
    float breath = 0.5 + 0.5 * sin(GameTime * 6.2831853 * 400.0);
    vec2 centered = texCoord - 0.5;
    float edge = smoothstep(0.25, 0.75, length(centered) * (1.15 + 0.1 * breath));
    vec3 vignetted = mix(tinted, HazeColor.rgb * 0.12, edge * Vignette);

    fragColor = vec4(vignetted, 1.0);
}
