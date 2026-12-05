@msgr_quicksnap_fireworks_fetch.glsl






uniform highp usampler2D uStars;

FwStarGpu fwFetchStar(int record) {
FwStarGpu g;
g.r0 = texelFetch(uStars, ivec2(0, record), 0);
g.r1 = texelFetch(uStars, ivec2(1, record), 0);
g.r2 = texelFetch(uStars, ivec2(2, record), 0);
g.r3 = texelFetch(uStars, ivec2(3, record), 0);
g.r4 = texelFetch(uStars, ivec2(4, record), 0);
return g;
}
@msgr_quicksnap_fireworks_fuse_frag.glsl





precision highp float;
uniform vec4 uFrame0;
uniform vec4 uFrame1;
flat in vec4 vPoints01;
flat in vec4 vPoints23;
flat in vec2 vSpark;
in vec2 vP;
layout(location = 0) out vec4 oColor;



const float TRAIL_HALF_WIDTH = 1.2f;
const float GLOW_SIGMA_PX = 4.0f;
const float SPARK_RADIUS = 12.0f;
const vec4 GLOW_AT_SPARK = vec4(1.0f, 210.0f / 255.0f, 140.0f / 255.0f, 0.855f);
const vec4 TRAIL_AT_TAIL = vec4(1.0f, 200.0f / 255.0f, 120.0f / 255.0f, 0.0f);
const vec4 TRAIL_AT_SPARK = vec4(1.0f, 236.0f / 255.0f, 190.0f / 255.0f, 0.95f);
const vec4 SPARK_CENTER = vec4(1.0f, 1.0f, 1.0f, 1.0f);
const vec4 SPARK_MID = vec4(1.0f, 220.0f / 255.0f, 150.0f / 255.0f, 0.9f);
const vec4 SPARK_EDGE = vec4(1.0f, 150.0f / 255.0f, 60.0f / 255.0f, 0.0f);
const float SPARK_MID_AT = 0.35f;

#ifdef FW_HDR_OUTPUT

const mat3 SRGB_TO_DISPLAY_P3 =
mat3(0.8225f, 0.0332f, 0.0171f, 0.1774f, 0.9669f, 0.0724f, 0.0f, 0.0f, 0.9108f);

vec3 decodeSrgb(vec3 c) {
return mix(c / 12.92f, pow((c + 0.055f) / 1.055f, vec3(2.4f)), step(vec3(0.04045f), c));
}

vec3 encodeSrgb(vec3 c) {
vec3 x = clamp(c, 0.0f, 1.0f);
return mix(x * 12.92f, 1.055f * pow(x, vec3(1.0f / 2.4f)) - 0.055f, step(vec3(0.0031308f), x));
}
#endif


float erf(float x) {
float a = abs(x);
float t = 1.0f / (1.0f + 0.3275911f * a);
float y = ((((1.061405429f * t - 1.453152027f) * t + 1.421413741f) * t - 0.284496736f) * t +
0.254829592f) * t;
return sign(x) * (1.0f - y * exp(-a * a));
}

float findSegmentDistance(vec2 p, vec2 a, vec2 b) {
vec2 pa = p - a;
vec2 ba = b - a;
return length(pa - ba * clamp(dot(pa, ba) / max(dot(ba, ba), 1e-12f), 0.0f, 1.0f));
}

vec4 premultiply(vec4 c) {
return vec4(c.rgb * c.a, c.a);
}

void main() {
float scale = uFrame0.z;
vec4 c = vec4(0.0f);
vec2 tail = vPoints01.xy;
vec2 axis = vSpark - tail;

if (dot(axis, axis) > 0.0f) {
float d = min(
min(findSegmentDistance(vP, tail, vPoints01.zw),
findSegmentDistance(vP, vPoints01.zw, vPoints23.xy)),
min(findSegmentDistance(vP, vPoints23.xy, vPoints23.zw),
findSegmentDistance(vP, vPoints23.zw, vSpark)));
float along = clamp(dot(vP - tail, axis) / dot(axis, axis), 0.0f, 1.0f);
float s = GLOW_SIGMA_PX / scale * 1.41421356f;
float glowCover = 0.5f * (erf((TRAIL_HALF_WIDTH - d) / s) + erf((TRAIL_HALF_WIDTH + d) / s));
c = premultiply(vec4(GLOW_AT_SPARK.rgb, GLOW_AT_SPARK.a * along)) * glowCover;
float trailCover = clamp(0.5f - (d - TRAIL_HALF_WIDTH) * scale, 0.0f, 1.0f);
vec4 trail = premultiply(mix(TRAIL_AT_TAIL, TRAIL_AT_SPARK, along)) * trailCover;
c = trail + (1.0f - trail.a) * c;
}
float r = length(vP - vSpark);
float u = min(r / SPARK_RADIUS, 1.0f);
vec4 sparkColor = u <= SPARK_MID_AT
? mix(SPARK_CENTER, SPARK_MID, u / SPARK_MID_AT)
: mix(SPARK_MID, SPARK_EDGE, (u - SPARK_MID_AT) / (1.0f - SPARK_MID_AT));
vec4 spark =
premultiply(sparkColor) * clamp(0.5f - (r - SPARK_RADIUS) * scale, 0.0f, 1.0f);
c = spark + (1.0f - spark.a) * c;
#ifdef FW_HDR_OUTPUT
if (c.a > 0.0f) {
vec3 p3 = SRGB_TO_DISPLAY_P3 * decodeSrgb(c.rgb / c.a) / max(1.0f, uFrame1.y);
c.rgb = encodeSrgb(p3) * c.a;
}
#endif
oColor = c;
}
@msgr_quicksnap_fireworks_fuse_vert.glsl



uniform vec4 uFrame0;
uniform vec2 uViewPt;

uniform vec4 uFuses[12];

flat out vec4 vPoints01;
flat out vec4 vPoints23;
flat out vec2 vSpark;
out vec2 vP;

const float SPARK_RADIUS = 12.0f;

void main() {
vec4 points01 = uFuses[gl_InstanceID * 3];
vec4 points23 = uFuses[gl_InstanceID * 3 + 1];
vec2 spark = uFuses[gl_InstanceID * 3 + 2].xy;
vec2 low = min(min(min(points01.xy, points01.zw), min(points23.xy, points23.zw)), spark);
vec2 high = max(max(max(points01.xy, points01.zw), max(points23.xy, points23.zw)), spark);

float reach = SPARK_RADIUS + 1.0f / uFrame0.z;
vec2 p = vec2(
(gl_VertexID & 1) != 0 ? high.x + reach : low.x - reach,
(gl_VertexID & 2) != 0 ? high.y + reach : low.y - reach);
vP = p;
vPoints01 = points01;
vPoints23 = points23;
vSpark = spark;
#ifdef FW_TOP_ROW_FIRST
gl_Position = vec4(p / uViewPt * 2.0f - 1.0f, 0.0f, 1.0f);
#else
gl_Position = vec4(p / uViewPt * vec2(2.0f, -2.0f) + vec2(-1.0f, 1.0f), 0.0f, 1.0f);
#endif
}
@msgr_quicksnap_fireworks_glow.glsl









#ifndef FW_GLOW_H
#define FW_GLOW_H




#define FW_SMOKE_MAX_DENSITY 1.1f
FW_FN float fwPuffDensity(float2 p, float2 center, float radius, float density) {
float dx = (p.x - center.x) / radius;
float dy = (p.y - center.y) / radius;
return density * exp(-(dx * dx + dy * dy) * 1.7f);
}



FW_FN float fwRoomShare(float c, float g) {
return g > 0.0f ? g / max(1.0f - c, 1e-6f) : 0.0f;
}





FW_FN float fwGlowShare(float3 c, float3 g) {
float q = max(fwRoomShare(c.r, g.r), max(fwRoomShare(c.g, g.g), fwRoomShare(c.b, g.b)));
return q > 1e-6f ? (1.0f - exp(-q)) / q : 1.0f;
}



FW_FN float3 fwAddedLight(float3 nearLight, float3 wideLight, float density) {
return wideLight * 0.08f +
(float3(0.014f, 0.014f, 0.018f) + wideLight * 0.55f + nearLight * 0.15f) * density;
}









FW_FN FwPixel fwGlowPixel(float3 hdr, float3 nearLight, float3 wideLight, float density, FwFrame f, float noise) {
FwPixel fireworks = fwResolvePixel(hdr, f, 0.0f);
float3 added = fwAddedLight(nearLight, wideLight, density);
float3 glow = float3(fwLinearToSrgb(added.r), fwLinearToSrgb(added.g), fwLinearToSrgb(added.b));
glow = glow * fwGlowShare(float3(fireworks.r, fireworks.g, fireworks.b), glow);
float3 rgb = float3(fireworks.r + glow.r, fireworks.g + glow.g, fireworks.b + glow.b);

float lift = noise * min(1.0f, fwMaxc(rgb) * 255.0f) / 255.0f;
float smoke = density > 0.0f ? 1.0f - fw_pow(1.0f - 0.25f * density, 1.0f / 2.2f) : 0.0f;
FwPixel p;
p.r = fwClamp01(rgb.r + lift);
p.g = fwClamp01(rgb.g + lift);
p.b = fwClamp01(rgb.b + lift);
p.a = 1.0f - (1.0f - smoke) * max(0.0f, 1.0f - min(glow.r, min(glow.g, glow.b)) - fireworks.a);
return p;
}




FW_FN float fwPageCover(float meanLuma) {
return 0.9f * fwSmoothstep(0.25f, 0.75f, meanLuma);
}



FW_FN float fwLitContent(float x, float m, float added) {
return fwLinearToSrgb(fwSrgbToLinear(x) * m + added);
}





FW_FN float fwLitSlope(float x, float lit, float m, float added) {
if (x > 0.999f) {
float lo = max(0.0f, x - 1.0f / 512.0f);
float hi = min(1.0f, x + 1.0f / 512.0f);
return (fwLitContent(hi, m, added) - fwLitContent(lo, m, added)) / (hi - lo);
}

return (fwLinearToSrgb(m + added) - lit) / (1.0f - x);
}









FW_FN FwPixel fwContentGlowPixel(float3 hdr, float3 nearLight, float3 wideLight, float density, float3 content, float pageCover, FwFrame f, float noise) {
FwPixel fireworks = fwResolvePixel(hdr, f, 0.0f);
float m = 1.0f - 0.25f * density;
float3 added = fwAddedLight(nearLight, wideLight, density);
float3 lit = float3(fwLitContent(content.r, m, added.r), fwLitContent(content.g, m, added.g),
fwLitContent(content.b, m, added.b));
float k = fwClamp01(max(fwLitSlope(content.r, lit.r, m, added.r),
max(fwLitSlope(content.g, lit.g, m, added.g), fwLitSlope(content.b, lit.b, m, added.b))));
float under = 1.0f - pageCover * max(fireworks.r, max(fireworks.g, fireworks.b));
float3 composite = float3(fireworks.r + (1.0f - fireworks.a) * content.r,
fireworks.g + (1.0f - fireworks.a) * content.g, fireworks.b + (1.0f - fireworks.a) * content.b);
under = under * fwGlowShare(composite, float3(lit.r - content.r, lit.g - content.g, lit.b - content.b) * under);
float3 rgb = float3(max(0.0f, fireworks.r + under * (lit.r - k * content.r)),
max(0.0f, fireworks.g + under * (lit.g - k * content.g)),
max(0.0f, fireworks.b + under * (lit.b - k * content.b)));
float lift = noise * min(1.0f, fwMaxc(rgb) * 255.0f) / 255.0f;
FwPixel p;
p.r = fwClamp01(rgb.r + lift);
p.g = fwClamp01(rgb.g + lift);
p.b = fwClamp01(rgb.b + lift);
p.a = fwClamp01(fireworks.a + under * (1.0f - k));
return p;
}




FW_FN FwPixel fwCardGlowPixel(float3 hdr, float3 nearLight, float3 wideLight, float density, float coverage, float3 content, float pageCover, FwFrame f, float noise) {
float onCardDensity = density * coverage;
if (coverage >= 1.0f) {
return fwContentGlowPixel(hdr, nearLight, wideLight, onCardDensity, content, pageCover, f, noise);
}
FwPixel offCard = fwGlowPixel(hdr, nearLight, wideLight, onCardDensity, f, noise);
if (coverage <= 0.0f) {
return offCard;
}
FwPixel onCard = fwContentGlowPixel(hdr, nearLight, wideLight, onCardDensity, content, pageCover, f, noise);
FwPixel p;
p.r = fwMix(offCard.r, onCard.r, coverage);
p.g = fwMix(offCard.g, onCard.g, coverage);
p.b = fwMix(offCard.b, onCard.b, coverage);
p.a = fwMix(offCard.a, onCard.a, coverage);
return p;
}

#endif
@msgr_quicksnap_fireworks_glow_pass_frag.glsl













#define FW_GLOW_PASS_NEAR 0
#define FW_GLOW_PASS_WIDE 1
#define FW_GLOW_PASS_BLUR 2
#define FW_GLOW_PASS_DENSITY 3

#define FW_GLOW_MAX_PUFFS 24
uniform highp sampler2D uSource;
uniform int uPass;
uniform ivec2 uScreen;
uniform ivec2 uGrid;
uniform int uDivisor;
uniform ivec4 uLightBox;
uniform vec2 uBlurStep;
uniform int uPuffCount;
uniform vec4 uPuffs[FW_GLOW_MAX_PUFFS];
layout(location = 0) out vec4 oGlow;


const float GLOW_BLUR[9] = float[9](0.1631195f, 0.1504878f, 0.11798249f, 0.0781202f, 0.04314736f,
0.0194346f, 0.00685584f, 0.0017496f, 0.00026244f);



float smokeDensity() {
vec2 p = gl_FragCoord.xy / vec2(uGrid) * vec2(uScreen);
float density = 0.0f;
for (int k = 0; k < uPuffCount; k++) {
density += fwPuffDensity(p, uPuffs[k].xy, uPuffs[k].z, uPuffs[k].w);
}
return min(density, FW_SMOKE_MAX_DENSITY);
}

vec4 nearLight() {
ivec2 t = ivec2(gl_FragCoord.xy);
vec3 sum = vec3(0.0f);
for (int j = 0; j < uDivisor; j++) {
int y = min(uScreen.y - 1, t.y * uDivisor + j);
for (int i = 0; i < uDivisor; i++) {
int x = min(uScreen.x - 1, t.x * uDivisor + i);
if (x >= uLightBox.x && y >= uLightBox.y && x < uLightBox.z && y < uLightBox.w) {
sum += texelFetch(uSource, ivec2(x, y), 0).rgb;
}
}
}
return vec4(sum / float(uDivisor * uDivisor), smokeDensity());
}

vec4 wideLight() {
int r = 16 / uDivisor;
float mid = 0.5f * float(r - 1);
ivec2 last = textureSize(uSource, 0) - 1;
ivec2 origin = ivec2(gl_FragCoord.xy) * r;
vec3 sum = vec3(0.0f);
for (int j = -r / 2; j < r + r / 2; j++) {
int y = clamp(origin.y + j, 0, last.y);
for (int i = -r / 2; i < r + r / 2; i++) {
float weight = (float(r) - abs(float(i) - mid)) * (float(r) - abs(float(j) - mid));
sum += weight * texelFetch(uSource, ivec2(clamp(origin.x + i, 0, last.x), y), 0).rgb;
}
}
return vec4(sum / float(r * r * r * r), 0.0f);
}

vec4 blurredLight() {
vec2 center = gl_FragCoord.xy / vec2(uGrid);
vec3 sum = texture(uSource, center).rgb * GLOW_BLUR[0];
for (int k = 1; k <= 8; k++) {
vec2 offset = uBlurStep * float(k);
sum += GLOW_BLUR[k] *
(texture(uSource, center + offset).rgb + texture(uSource, center - offset).rgb);
}
return vec4(sum, smokeDensity());
}

void main() {
if (uPass == FW_GLOW_PASS_NEAR) {
oGlow = nearLight();
} else if (uPass == FW_GLOW_PASS_WIDE) {
oGlow = wideLight();
} else if (uPass == FW_GLOW_PASS_BLUR) {
oGlow = blurredLight();
} else {
oGlow = vec4(0.0f, 0.0f, 0.0f, smokeDensity());
}
}
@msgr_quicksnap_fireworks_glow_resolve_frag.glsl






uniform highp sampler2D uHdr;
uniform highp sampler2D uNear;
uniform highp sampler2D uWide;
uniform highp sampler2D uCardMap;
uniform highp sampler2D uCardCoverage;
uniform vec4 uFrame0;
uniform vec4 uFrame1;
uniform uint uFrameIndex;
uniform ivec4 uLightBox;


uniform bool uReadsNear;
uniform bool uHasCard;
uniform vec4 uCardBox;
uniform float uCardMeanLuma;
layout(location = 0) out vec4 oColor;

void main() {
FwFrameGpu fg;
fg.r0 = uFrame0;
fg.r1 = uFrame1;
FwFrame f = fwUnpackFrame(fg);
ivec2 px = ivec2(gl_FragCoord.xy);
vec2 size = vec2(textureSize(uHdr, 0));
bool isLit = px.x >= uLightBox.x && px.y >= uLightBox.y && px.x < uLightBox.z &&
px.y < uLightBox.w;
vec3 light = isLit ? texelFetch(uHdr, px, 0).rgb : vec3(0.0f);
vec2 uv = gl_FragCoord.xy / size;
vec4 wide = texture(uWide, uv);
vec4 near = uReadsNear ? texture(uNear, uv) : vec4(0.0f, 0.0f, 0.0f, wide.a);
vec2 cardUV = (vec2(gl_FragCoord.x, size.y - gl_FragCoord.y) - uCardBox.xy) * uCardBox.zw;
bool isInCardBox = uHasCard && all(greaterThanEqual(cardUV, vec2(0.0f))) &&
all(lessThanEqual(cardUV, vec2(1.0f)));
float coverage = isInCardBox ? texture(uCardCoverage, cardUV).r : 0.0f;
vec3 content = isInCardBox ? texture(uCardMap, cardUV).rgb : vec3(0.0f);
FwPixel p = fwCardGlowPixel(light, near.rgb, wide.rgb, near.a, coverage, content,
fwPageCover(uCardMeanLuma), f, fwDitherNoise(uint(px.x), uint(px.y), uFrameIndex));
oColor = vec4(p.r, p.g, p.b, p.a);
}
@msgr_quicksnap_fireworks_model.glsl




























#ifndef FW_MODEL_H
#define FW_MODEL_H

#define FW_MOTION_BURST 0
#define FW_MOTION_ROCKET 1
#define FW_SLOTS_NONE 0
#define FW_SLOTS_STREAM 1
#define FW_SLOTS_POPS 2


#define FW_STAR_MAT_MASK 0xffffu
#define FW_STAR_NO_SLOTS 0x10000u



struct FwStar {
float t0 FW_DEFAULT(0.0f);
float life FW_DEFAULT(1.0f);
float2 o FW_DEFAULT(float2(0.0f, 0.0f));
float2 d FW_DEFAULT(float2(0.0f, 0.0f));
float v0 FW_DEFAULT(0.0f);
float k FW_DEFAULT(0.01f);
float2 u0 FW_DEFAULT(float2(0.0f, 0.0f));
float2 vterm FW_DEFAULT(float2(0.0f, 0.0f));
float tf FW_DEFAULT(0.5f);
float size FW_DEFAULT(1.5f);
float gain FW_DEFAULT(1.0f);
uint seed FW_DEFAULT(0u);
uint colMain FW_DEFAULT(0xffffffu);
uint colAlt FW_DEFAULT(0xffffffu);
uint colEmber FW_DEFAULT(0xffffffu);
uint mat FW_DEFAULT(0u);
};


struct FwMaterial {
int motion FW_DEFAULT(FW_MOTION_BURST);
float fadeIn FW_DEFAULT(0.03f);
float igniteGain FW_DEFAULT(2.5f);
float igniteTime FW_DEFAULT(0.08f);
float sustainEnd FW_DEFAULT(0.8f);
float fadeFrom FW_DEFAULT(0.75f);
float fadePow FW_DEFAULT(2.0f);
float pulseRise FW_DEFAULT(0.0f);
float pulseHold FW_DEFAULT(0.0f);
float pulseDecay FW_DEFAULT(0.0f);
float flickerDepth FW_DEFAULT(0.12f);
float flickerHz FW_DEFAULT(18.0f);
float twinkleDepth FW_DEFAULT(0.0f);
float twinkleHzMin FW_DEFAULT(3.0f);
float twinkleHzMax FW_DEFAULT(7.0f);
float strobeDepth FW_DEFAULT(0.0f);
float strobeHz FW_DEFAULT(10.0f);
float strobeDuty FW_DEFAULT(0.3f);
float strobeFrom FW_DEFAULT(0.3f);
float3 hot FW_DEFAULT(float3(1.0f, 0.92f, 0.81f));
float hotTime FW_DEFAULT(0.08f);
float altAt FW_DEFAULT(2.0f);
float altWidth FW_DEFAULT(0.1f);
float2 altStagger FW_DEFAULT(float2(0.0f, 0.0f));
float altJitter FW_DEFAULT(0.03f);
float emberFrom FW_DEFAULT(0.7f);
float headGain FW_DEFAULT(1.0f);
float coreWhite FW_DEFAULT(0.55f);
float haloGain FW_DEFAULT(0.25f);
float haloScale FW_DEFAULT(4.0f);
float ringGain FW_DEFAULT(0.0f);
float ringRadius FW_DEFAULT(2.2f);
float ringWidth FW_DEFAULT(0.6f);
float shutter FW_DEFAULT(1.0f / 60.0f);
float sizeEnd FW_DEFAULT(1.0f);
float sizeTime FW_DEFAULT(0.0f);
float swell FW_DEFAULT(0.0f);
float darkBeat FW_DEFAULT(0.0f);
int ribbonPieces FW_DEFAULT(0);
float ribbonTau FW_DEFAULT(0.3f);
float ribbonGain FW_DEFAULT(0.35f);
float ribbonWidth FW_DEFAULT(0.6f);
float ribbonTaperTail FW_DEFAULT(1.5f);
float ribbonTaperHead FW_DEFAULT(0.0f);
float ribbonSag FW_DEFAULT(0.0f);
float ribbonColorMix FW_DEFAULT(0.0f);
float ribbonEmber FW_DEFAULT(0.5f);
float ribbonCoreWhite FW_DEFAULT(0.3f);
float ribbonHaloGain FW_DEFAULT(0.12f);
float ribbonHaloScale FW_DEFAULT(2.5f);
float3 trail FW_DEFAULT(float3(1.0f, 0.71f, 0.28f));
int slotMode FW_DEFAULT(FW_SLOTS_NONE);
int slots FW_DEFAULT(0);
float slotRate FW_DEFAULT(40.0f);
float slotFrom FW_DEFAULT(0.0f);
float slotTo FW_DEFAULT(1.0f);
float slotWindow FW_DEFAULT(0.0f);
float slotDelay FW_DEFAULT(0.0f);
float slotDelayJitter FW_DEFAULT(0.0f);
float slotRise FW_DEFAULT(0.01f);
float slotHold FW_DEFAULT(0.04f);
float slotDecay FW_DEFAULT(0.1f);
float slotSize FW_DEFAULT(0.6f);
float slotGain FW_DEFAULT(1.0f);
float slotCoreWhite FW_DEFAULT(0.7f);
float slotHaloGain FW_DEFAULT(0.15f);
float slotHaloScale FW_DEFAULT(2.5f);
float slotRingGain FW_DEFAULT(0.0f);
float slotSpeed FW_DEFAULT(15.0f);
float slotInherit FW_DEFAULT(0.15f);
float slotFall FW_DEFAULT(30.0f);
float slotTf FW_DEFAULT(0.4f);
float slotRadiusMin FW_DEFAULT(0.0f);
float slotRadiusMax FW_DEFAULT(0.0f);
float slotTwinkle FW_DEFAULT(0.0f);
float slotUseParent FW_DEFAULT(1.0f);
float3 slotColor FW_DEFAULT(float3(1.0f, 0.9f, 0.7f));
float3 slotColorEnd FW_DEFAULT(float3(1.0f, 0.45f, 0.1f));
float killAt FW_DEFAULT(1e9f);
float hotHalo FW_DEFAULT(1.0f);
float haloTint FW_DEFAULT(0.0f);
float styleFrom FW_DEFAULT(0.0f);
float styleTo FW_DEFAULT(1.0f);
float haloGainEnd FW_DEFAULT(-1.0f);
float coreWhiteEnd FW_DEFAULT(-1.0f);
float ringGainEnd FW_DEFAULT(-1.0f);
float reliteAt FW_DEFAULT(0.5f);
float reliteGain FW_DEFAULT(0.0f);
float reliteWidth FW_DEFAULT(0.1f);
float ribbonShrinkFrom FW_DEFAULT(0.0f);
float ribbonShrinkTo FW_DEFAULT(0.0f);
float flakeAmp FW_DEFAULT(0.0f);
float flakeSpin FW_DEFAULT(4.0f);
float slotFlakeAmp FW_DEFAULT(0.0f);
float slotColorFromStar FW_DEFAULT(0.0f);
float slotWindowPow FW_DEFAULT(1.0f);
float slotBirthJitter FW_DEFAULT(0.0f);
float slotRingRadius FW_DEFAULT(2.2f);
float slotRingWidth FW_DEFAULT(0.6f);
};


struct FwFrame {
float now FW_DEFAULT(0.0f);
float dt FW_DEFAULT(1.0f / 60.0f);
float scale FW_DEFAULT(3.0f);
float exposure FW_DEFAULT(1.0f);
float occlusion FW_DEFAULT(0.0f);
float headroom FW_DEFAULT(1.0f);
float reserved6 FW_DEFAULT(0.0f);
};


struct FwStarGpu {
uint4 r0, r1, r2, r3, r4;
};

struct FwMaterialGpu {
uint4 r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26;
};

struct FwFrameGpu {
float4 r0, r1;
};


FW_FN FwStar fwUnpackStar(FwStarGpu g) {
FwStar s;
s.t0 = fw_asfloat(g.r0.x);
s.life = fw_asfloat(g.r0.y);
s.o = float2(fw_asfloat(g.r0.z), fw_asfloat(g.r0.w));
s.d = float2(fw_asfloat(g.r1.x), fw_asfloat(g.r1.y));
s.v0 = fw_asfloat(g.r1.z);
s.k = fw_asfloat(g.r1.w);
s.u0 = float2(fw_asfloat(g.r2.x), fw_asfloat(g.r2.y));
s.vterm = float2(fw_asfloat(g.r2.z), fw_asfloat(g.r2.w));
s.tf = fw_asfloat(g.r3.x);
s.size = fw_asfloat(g.r3.y);
s.gain = fw_asfloat(g.r3.z);
s.seed = g.r3.w;
s.colMain = g.r4.x;
s.colAlt = g.r4.y;
s.colEmber = g.r4.z;
s.mat = g.r4.w;
return s;
}


FW_FN FwMaterial fwUnpackMaterial(FwMaterialGpu g) {
FwMaterial s;
s.motion = int(g.r0.x);
s.fadeIn = fw_asfloat(g.r0.y);
s.igniteGain = fw_asfloat(g.r0.z);
s.igniteTime = fw_asfloat(g.r0.w);
s.sustainEnd = fw_asfloat(g.r1.x);
s.fadeFrom = fw_asfloat(g.r1.y);
s.fadePow = fw_asfloat(g.r1.z);
s.pulseRise = fw_asfloat(g.r1.w);
s.pulseHold = fw_asfloat(g.r2.x);
s.pulseDecay = fw_asfloat(g.r2.y);
s.flickerDepth = fw_asfloat(g.r2.z);
s.flickerHz = fw_asfloat(g.r2.w);
s.twinkleDepth = fw_asfloat(g.r3.x);
s.twinkleHzMin = fw_asfloat(g.r3.y);
s.twinkleHzMax = fw_asfloat(g.r3.z);
s.strobeDepth = fw_asfloat(g.r3.w);
s.strobeHz = fw_asfloat(g.r4.x);
s.strobeDuty = fw_asfloat(g.r4.y);
s.strobeFrom = fw_asfloat(g.r4.z);
s.hot = float3(fw_asfloat(g.r4.w), fw_asfloat(g.r5.x), fw_asfloat(g.r5.y));
s.hotTime = fw_asfloat(g.r5.z);
s.altAt = fw_asfloat(g.r5.w);
s.altWidth = fw_asfloat(g.r6.x);
s.altStagger = float2(fw_asfloat(g.r6.y), fw_asfloat(g.r6.z));
s.altJitter = fw_asfloat(g.r6.w);
s.emberFrom = fw_asfloat(g.r7.x);
s.headGain = fw_asfloat(g.r7.y);
s.coreWhite = fw_asfloat(g.r7.z);
s.haloGain = fw_asfloat(g.r7.w);
s.haloScale = fw_asfloat(g.r8.x);
s.ringGain = fw_asfloat(g.r8.y);
s.ringRadius = fw_asfloat(g.r8.z);
s.ringWidth = fw_asfloat(g.r8.w);
s.shutter = fw_asfloat(g.r9.x);
s.sizeEnd = fw_asfloat(g.r9.y);
s.sizeTime = fw_asfloat(g.r9.z);
s.swell = fw_asfloat(g.r9.w);
s.darkBeat = fw_asfloat(g.r10.x);
s.ribbonPieces = int(g.r10.y);
s.ribbonTau = fw_asfloat(g.r10.z);
s.ribbonGain = fw_asfloat(g.r10.w);
s.ribbonWidth = fw_asfloat(g.r11.x);
s.ribbonTaperTail = fw_asfloat(g.r11.y);
s.ribbonTaperHead = fw_asfloat(g.r11.z);
s.ribbonSag = fw_asfloat(g.r11.w);
s.ribbonColorMix = fw_asfloat(g.r12.x);
s.ribbonEmber = fw_asfloat(g.r12.y);
s.ribbonCoreWhite = fw_asfloat(g.r12.z);
s.ribbonHaloGain = fw_asfloat(g.r12.w);
s.ribbonHaloScale = fw_asfloat(g.r13.x);
s.trail = float3(fw_asfloat(g.r13.y), fw_asfloat(g.r13.z), fw_asfloat(g.r13.w));
s.slotMode = int(g.r14.x);
s.slots = int(g.r14.y);
s.slotRate = fw_asfloat(g.r14.z);
s.slotFrom = fw_asfloat(g.r14.w);
s.slotTo = fw_asfloat(g.r15.x);
s.slotWindow = fw_asfloat(g.r15.y);
s.slotDelay = fw_asfloat(g.r15.z);
s.slotDelayJitter = fw_asfloat(g.r15.w);
s.slotRise = fw_asfloat(g.r16.x);
s.slotHold = fw_asfloat(g.r16.y);
s.slotDecay = fw_asfloat(g.r16.z);
s.slotSize = fw_asfloat(g.r16.w);
s.slotGain = fw_asfloat(g.r17.x);
s.slotCoreWhite = fw_asfloat(g.r17.y);
s.slotHaloGain = fw_asfloat(g.r17.z);
s.slotHaloScale = fw_asfloat(g.r17.w);
s.slotRingGain = fw_asfloat(g.r18.x);
s.slotSpeed = fw_asfloat(g.r18.y);
s.slotInherit = fw_asfloat(g.r18.z);
s.slotFall = fw_asfloat(g.r18.w);
s.slotTf = fw_asfloat(g.r19.x);
s.slotRadiusMin = fw_asfloat(g.r19.y);
s.slotRadiusMax = fw_asfloat(g.r19.z);
s.slotTwinkle = fw_asfloat(g.r19.w);
s.slotUseParent = fw_asfloat(g.r20.x);
s.slotColor = float3(fw_asfloat(g.r20.y), fw_asfloat(g.r20.z), fw_asfloat(g.r20.w));
s.slotColorEnd = float3(fw_asfloat(g.r21.x), fw_asfloat(g.r21.y), fw_asfloat(g.r21.z));
s.killAt = fw_asfloat(g.r21.w);
s.hotHalo = fw_asfloat(g.r22.x);
s.haloTint = fw_asfloat(g.r22.y);
s.styleFrom = fw_asfloat(g.r22.z);
s.styleTo = fw_asfloat(g.r22.w);
s.haloGainEnd = fw_asfloat(g.r23.x);
s.coreWhiteEnd = fw_asfloat(g.r23.y);
s.ringGainEnd = fw_asfloat(g.r23.z);
s.reliteAt = fw_asfloat(g.r23.w);
s.reliteGain = fw_asfloat(g.r24.x);
s.reliteWidth = fw_asfloat(g.r24.y);
s.ribbonShrinkFrom = fw_asfloat(g.r24.z);
s.ribbonShrinkTo = fw_asfloat(g.r24.w);
s.flakeAmp = fw_asfloat(g.r25.x);
s.flakeSpin = fw_asfloat(g.r25.y);
s.slotFlakeAmp = fw_asfloat(g.r25.z);
s.slotColorFromStar = fw_asfloat(g.r25.w);
s.slotWindowPow = fw_asfloat(g.r26.x);
s.slotBirthJitter = fw_asfloat(g.r26.y);
s.slotRingRadius = fw_asfloat(g.r26.z);
s.slotRingWidth = fw_asfloat(g.r26.w);
return s;
}


FW_FN FwFrame fwUnpackFrame(FwFrameGpu g) {
FwFrame s;
s.now = g.r0.x;
s.dt = g.r0.y;
s.scale = g.r0.z;
s.exposure = g.r0.w;
s.occlusion = g.r1.x;
s.headroom = g.r1.y;
s.reserved6 = g.r1.z;
return s;
}




FW_FN float fwClamp01(float x) {
return min(1.0f, max(0.0f, x));
}

FW_FN float fwMix(float a, float b, float t) {
return a + (b - a) * t;
}
FW_FN float2 fwMix2(float2 a, float2 b, float t) {
return a * (1.0f - t) + b * t;
}
FW_FN float3 fwMix3(float3 a, float3 b, float t) {
return a * (1.0f - t) + b * t;
}

FW_FN float fwSmoothstep(float e0, float e1, float x) {
if (e1 <= e0) {
return x < e0 ? 0.0f : 1.0f;
}
float t = fwClamp01((x - e0) / (e1 - e0));
return t * t * (3.0f - 2.0f * t);
}
FW_FN float2 fwNormalizeOr(float2 a, float2 fallback) {
float l = length(a);
return l > 1e-6f ? a * (1.0f / l) : fallback;
}
FW_FN float fwMaxc(float3 c) {
return max(c.r, max(c.g, c.b));
}
FW_FN float3 fwGray(float v) {
return float3(v, v, v);
}


FW_FN float fwSrgbToLinear(float c) {
return c <= 0.04045f ? c / 12.92f : fw_pow((c + 0.055f) / 1.055f, 2.4f);
}
FW_FN float fwLinearToSrgb(float c) {
float x = fwClamp01(c);
return x <= 0.0031308f ? x * 12.92f : 1.055f * fw_pow(x, 1.0f / 2.4f) - 0.055f;
}


FW_FN float fwLinearToSrgbExt(float c) {
float x = max(0.0f, c);
return x <= 0.0031308f ? x * 12.92f : 1.055f * fw_pow(x, 1.0f / 2.4f) - 0.055f;
}

FW_FN float3 fwUnpackColor(uint rgb) {
return float3(fwSrgbToLinear(float((rgb >> 16u) & 255u) / 255.0f),
fwSrgbToLinear(float((rgb >> 8u) & 255u) / 255.0f),
fwSrgbToLinear(float(rgb & 255u) / 255.0f));
}


FW_FN uint fwHash(uint v) {
uint x = v;
x ^= x >> 16u;
x *= 0x7feb352du;
x ^= x >> 15u;
x *= 0x846ca68bu;
x ^= x >> 16u;
return x;
}

FW_FN float fwHash01(uint seed, uint channel) {
return float(fwHash(seed ^ fwHash(channel + 0x9e3779b9u)) >> 8u) * (1.0f / 16777216.0f);
}

FW_FN float fwValueNoise(float x, uint seed) {
float i = floor(x);
float f = x - i;
float u = f * f * (3.0f - 2.0f * f);
uint n = uint(int(i));
return fwMix(fwHash01(seed, n * 2u + 17u), fwHash01(seed, n * 2u + 19u), u);
}




FW_FN float fwRadialDistance(float v0, float k, float t) {
return log(1.0f + k * v0 * t) / k;
}
FW_FN float fwRadialSpeed(float v0, float k, float t) {
return v0 / (1.0f + k * v0 * t);
}

FW_FN float2 fwLinearPart(float2 u0, float2 vterm, float tf, float t) {
return vterm * t + (u0 - vterm) * (tf * (1.0f - exp(-t / tf)));
}
FW_FN float2 fwLinearVelocity(float2 u0, float2 vterm, float tf, float t) {
return vterm + (u0 - vterm) * exp(-t / tf);
}

FW_FN float fwRocketEase(FwStar s, float tau) {
float x = fwClamp01(tau / s.life);
return 1.0f - fw_pow(1.0f - x, s.v0);
}
FW_FN float2 fwRocketPosition(FwStar s, float tau) {
float e = fwRocketEase(s, tau);
return s.o + s.d * (2.0f * (1.0f - e) * e) + s.u0 * (e * e);
}
FW_FN float2 fwRocketVelocity(FwStar s, float tau) {
float x = fwClamp01(tau / s.life);
if (x >= 1.0f) {
return float2(0.0f, 0.0f);
}
float e = 1.0f - fw_pow(1.0f - x, s.v0);
float de = s.v0 / s.life * fw_pow(1.0f - x, s.v0 - 1.0f);
return (s.d * (2.0f - 4.0f * e) + s.u0 * (2.0f * e)) * de;
}

FW_FN float2 fwStarPosition(FwStar s, FwMaterial m, float tau) {
if (m.motion == FW_MOTION_ROCKET) {
return fwRocketPosition(s, tau);
}
return s.o + s.d * fwRadialDistance(s.v0, s.k, tau) + fwLinearPart(s.u0, s.vterm, s.tf, tau);
}
FW_FN float2 fwStarVelocity(FwStar s, FwMaterial m, float tau) {
if (m.motion == FW_MOTION_ROCKET) {
return fwRocketVelocity(s, tau);
}
return s.d * fwRadialSpeed(s.v0, s.k, tau) + fwLinearVelocity(s.u0, s.vterm, s.tf, tau);
}




FW_FN FwStar fwContinueMotion(FwStar parent, FwMaterial pm, float t, FwStar child) {
FwStar c = child;
c.t0 = parent.t0 + t;
c.o = fwStarPosition(parent, pm, t);
if (pm.motion == FW_MOTION_ROCKET) {
c.d = float2(0.0f, 0.0f);
c.v0 = 0.0f;
c.k = parent.k > 0.0f ? parent.k : 0.01f;
c.u0 = fwRocketVelocity(parent, t);
} else {
c.d = parent.d;
c.k = parent.k;
c.v0 = fwRadialSpeed(parent.v0, parent.k, t);
c.u0 = fwLinearVelocity(parent.u0, parent.vterm, parent.tf, t);
}
c.vterm = parent.vterm;
c.tf = parent.tf;
return c;
}




FW_FN float fwPulseIntegral(float x, float rise, float hold, float decay) {
if (x <= 0.0f) {
return 0.0f;
}
float area = 0.0f;
if (rise > 0.0f) {
float a = min(x, rise);
area += a * a / (2.0f * rise);
if (x <= rise) {
return area;
}
}
float h = min(x - rise, hold);
area += h;
if (x <= rise + hold) {
return area;
}
return area + decay * (1.0f - exp(-(x - rise - hold) / decay));
}


FW_FN float fwPulseBox(float x, float dt, float rise, float hold, float decay) {
return (fwPulseIntegral(x, rise, hold, decay) - fwPulseIntegral(x - dt, rise, hold, decay)) / dt;
}
FW_FN float fwPulseSpan(float rise, float hold, float decay) {
return rise + hold + 7.0f * decay;
}


FW_FN float fwSquareCumulative(float x, float duty) {
float fl = floor(x);
return fl * duty + min(x - fl, duty);
}
FW_FN float fwSquareBox(float x, float w, float duty) {
return (fwSquareCumulative(x, duty) - fwSquareCumulative(x - w, duty)) / w;
}




FW_FN float fwKillFadeTime() {
return 0.35f;
}
FW_FN float fwKillFade(FwStar s, FwMaterial m, float now) {
if (s.t0 >= m.killAt) {
return 0.0f;
}
return 1.0f - fwSmoothstep(m.killAt, m.killAt + fwKillFadeTime(), now);
}




FW_FN float fwBurnEnvelope(FwStar s, FwMaterial m, float tau) {
if (tau < 0.0f || tau > s.life) {
return 0.0f;
}
float u = tau / s.life;
float b = fwSmoothstep(0.0f, m.fadeIn, tau);
b *= 1.0f + (m.igniteGain - 1.0f) * exp(-tau / m.igniteTime);
b *= 1.0f + (m.sustainEnd - 1.0f) * u;
if (m.reliteGain != 0.0f) {
float tr = m.reliteAt * s.life;
float w = max(m.reliteWidth, 1e-3f);
b *= max(0.0f, 1.0f + m.reliteGain * fwSmoothstep(tr - w, tr, tau) *
(1.0f - fwSmoothstep(tr + w, tr + 3.0f * w, tau)));
}
float f = fwClamp01((u - m.fadeFrom) / max(1.0f - m.fadeFrom, 1e-3f));
b *= fw_pow(1.0f - f, m.fadePow);
return b * s.gain;
}
FW_FN float fwStarEnvelope(FwStar s, FwMaterial m, float tau, float dt) {
if (m.pulseDecay > 0.0f) {
return tau < 0.0f ? 0.0f : fwPulseBox(tau, dt, m.pulseRise, m.pulseHold, m.pulseDecay) * s.gain;
}
return fwBurnEnvelope(s, m, tau);
}



FW_FN float fwStarModulation(FwStar s, FwMaterial m, float tau, float dt) {
float x = 1.0f;
if (m.flickerDepth > 0.0f) {
x *= 1.0f + m.flickerDepth * (2.0f * fwValueNoise(m.flickerHz * tau, s.seed) - 1.0f);
}
if (m.twinkleDepth > 0.0f) {
float hz = fwMix(m.twinkleHzMin, m.twinkleHzMax, fwHash01(s.seed, 1u));
float w = fw_pow(0.5f + 0.5f * sin(6.2831853f * (hz * tau + fwHash01(s.seed, 2u))), 6.0f);
x *= 1.0f + m.twinkleDepth * (w * 4.433f - 1.0f);
}
if (m.strobeDepth > 0.0f) {
float on = fwSmoothstep(m.strobeFrom * s.life, m.strobeFrom * s.life + 0.05f, tau);
float hz = m.strobeHz * (0.85f + 0.3f * fwHash01(s.seed, 3u));
float sq = fwSquareBox(hz * tau + fwHash01(s.seed, 4u), hz * dt, m.strobeDuty);
x *= 1.0f + on * m.strobeDepth * (sq / m.strobeDuty - 1.0f);
}
return max(x, 0.0f);
}





FW_FN float3 fwStarBodyColor(FwStar s, FwMaterial m, float tau) {
float u = tau / s.life;
float3 c = fwUnpackColor(s.colMain);
if (m.altAt < 1.5f) {
float tc = m.altAt * s.life + dot(s.d, m.altStagger) +
m.altJitter * (2.0f * fwHash01(s.seed, 5u) - 1.0f);
float w = max(m.altWidth, 1e-3f);
c = fwMix3(c, fwUnpackColor(s.colAlt), fwSmoothstep(tc - 0.5f * w, tc + 0.5f * w, tau));
}
return fwMix3(c, fwUnpackColor(s.colEmber), fwSmoothstep(m.emberFrom, 1.0f, u));
}

FW_FN float fwHotWeight(FwMaterial m, float tau) {
return exp(-max(tau, 0.0f) / m.hotTime);
}
FW_FN float3 fwStarColor(FwStar s, FwMaterial m, float tau) {
return fwMix3(fwStarBodyColor(s, m, tau), m.hot, fwHotWeight(m, tau));
}




FW_FN float3 fwHotHaloColor(FwStar s, FwMaterial m, float tau) {
return fwMix3(fwStarBodyColor(s, m, tau), m.hot, fwHotWeight(m, tau) * m.hotHalo);
}
FW_FN float3 fwTintHalo(FwStar s, FwMaterial m, float3 h) {
float3 e = fwUnpackColor(s.colEmber);
return fwMix3(h, e * (fwMaxc(h) / max(fwMaxc(e), 1e-4f)), m.haloTint);
}

FW_FN float fwStarSize(FwStar s, FwMaterial m, float tau) {
float st = m.sizeTime > 0.0f ? m.sizeTime : s.life;
float r = s.size * (1.0f + (m.sizeEnd - 1.0f) * fwSmoothstep(0.0f, st, tau));
if (m.swell > 0.0f) {
float x = fwClamp01(tau / s.life);
r *= 1.0f + m.swell * fw_pow(x, 1.5f) * (1.0f - x) / 0.18590f;
}
return r;
}





struct FwPrim {
bool drawn FW_DEFAULT(false);
float2 a FW_DEFAULT(float2(0.0f, 0.0f));
float2 b FW_DEFAULT(float2(0.0f, 0.0f));
float ra FW_DEFAULT(1.0f);
float rb FW_DEFAULT(1.0f);
float3 coreA FW_DEFAULT(float3(0.0f, 0.0f, 0.0f));
float3 coreB FW_DEFAULT(float3(0.0f, 0.0f, 0.0f));
float3 haloA FW_DEFAULT(float3(0.0f, 0.0f, 0.0f));
float3 haloB FW_DEFAULT(float3(0.0f, 0.0f, 0.0f));
float haloGain FW_DEFAULT(0.25f);
float haloScale FW_DEFAULT(4.0f);
float ringGain FW_DEFAULT(0.0f);
float ringRadius FW_DEFAULT(2.2f);
float ringWidth FW_DEFAULT(0.6f);
float reachK FW_DEFAULT(10.0f);
int capA FW_DEFAULT(1);
int capB FW_DEFAULT(1);
float2 na FW_DEFAULT(float2(0.0f, 0.0f));
float2 nb FW_DEFAULT(float2(0.0f, 0.0f));


float flakeAmp FW_DEFAULT(0.0f);
float2 flakeK2 FW_DEFAULT(float2(0.0f, 0.0f));
float2 flakeK3 FW_DEFAULT(float2(0.0f, 0.0f));
float2 flakeK5 FW_DEFAULT(float2(0.0f, 0.0f));
};

FW_FN FwPrim fwPrimNone() {
FwPrim q;
q.drawn = false;
q.a = float2(0.0f, 0.0f);
q.b = float2(0.0f, 0.0f);
q.ra = 1.0f;
q.rb = 1.0f;
q.coreA = float3(0.0f, 0.0f, 0.0f);
q.coreB = float3(0.0f, 0.0f, 0.0f);
q.haloA = float3(0.0f, 0.0f, 0.0f);
q.haloB = float3(0.0f, 0.0f, 0.0f);
q.haloGain = 0.25f;
q.haloScale = 4.0f;
q.ringGain = 0.0f;
q.ringRadius = 2.2f;
q.ringWidth = 0.6f;
q.reachK = 10.0f;
q.capA = 1;
q.capB = 1;
q.na = float2(0.0f, 0.0f);
q.nb = float2(0.0f, 0.0f);
q.flakeAmp = 0.0f;
q.flakeK2 = float2(0.0f, 0.0f);
q.flakeK3 = float2(0.0f, 0.0f);
q.flakeK5 = float2(0.0f, 0.0f);
return q;
}





FW_FN FwPrim fwFlake(FwPrim q, float amp, float spin, uint key, uint ch, float t) {
FwPrim o = q;
float rot = 6.2831853f * fwHash01(key, ch) + spin * (2.0f * fwHash01(key, ch + 1u) - 1.0f) * t;
float tumble = spin * (0.6f + 0.8f * fwHash01(key, ch + 2u)) * t + 6.2831853f * fwHash01(key, ch + 3u);
float face = 0.5f + 0.5f * cos(2.0f * tumble);
float a3 = 3.0f * rot + 6.2831853f * fwHash01(key, ch + 4u);
float a5 = 5.0f * rot + 6.2831853f * fwHash01(key, ch + 5u);
o.flakeAmp = amp;
o.flakeK2 = float2(cos(2.0f * rot), sin(2.0f * rot)) * (0.12f + 0.43f * (1.0f - face));
o.flakeK3 = float2(cos(a3), sin(a3)) * (0.1f + 0.25f * fwHash01(key, ch + 6u));
o.flakeK5 = float2(cos(a5), sin(a5)) * (0.06f + 0.16f * fwHash01(key, ch + 7u));
float glint = fwMix(1.0f, 0.3f + 1.87f * face * face, amp);
o.coreA = q.coreA * glint;
o.coreB = q.coreB * glint;
o.haloA = q.haloA * glint;
o.haloB = q.haloB * glint;
o.reachK = max(q.reachK, 1.6f * (1.0f + 1.05f * amp));
return o;
}

FW_FN float fwReachFor(float haloGain, float haloScale, float ringGain, float ringRadius,
float ringWidth) {
float k = 2.6f;
if (haloGain > 0.0f) {
k = max(k, 2.4f * haloScale);
}
if (ringGain > 0.0f) {
k = max(k, ringRadius + 2.6f * ringWidth);
}
return k;
}



FW_FN float2 fwClampRadius(float r, float minR, float power) {
if (r >= minR) {
return float2(r, 1.0f);
}
return float2(minR, fw_pow(max(r, 0.0f) / minR, power));
}


FW_FN FwPrim fwShadeHead(FwStar s, FwMaterial m, FwFrame f) {
FwPrim q = fwPrimNone();
float tau = f.now - s.t0;
if (tau < 0.0f || tau > s.life || m.headGain <= 0.0f) {
return q;
}
float b = fwStarEnvelope(s, m, tau, f.dt) * fwStarModulation(s, m, tau, f.dt) * m.headGain *
fwKillFade(s, m, f.now);
if (m.darkBeat > 0.0f) {
b *= 1.0f - fwSmoothstep(s.life - m.darkBeat - 0.015f, s.life - m.darkBeat, tau);
}
if (b <= 0.0f) {
return q;
}
float2 p = fwStarPosition(s, m, tau);
float2 v = fwStarVelocity(s, m, tau);
float2 rc = fwClampRadius(fwStarSize(s, m, tau), 1.0f / f.scale, 2.0f);
float r = rc.x;
b *= rc.y;
float len = length(v) * m.shutter;
float norm = (2.0f * r) / (2.0f * r + len);
float3 c = fwStarColor(s, m, tau) * (b * norm);


float haloGain = m.haloGain;
float coreWhite = m.coreWhite;
float ringGain = m.ringGain;
if (m.haloGainEnd >= 0.0f || m.coreWhiteEnd >= 0.0f || m.ringGainEnd >= 0.0f) {
float w = fwSmoothstep(m.styleFrom * s.life, m.styleTo * s.life, tau);
if (m.haloGainEnd >= 0.0f) {
haloGain = fwMix(m.haloGain, m.haloGainEnd, w);
}
if (m.coreWhiteEnd >= 0.0f) {
coreWhite = fwMix(m.coreWhite, m.coreWhiteEnd, w);
}
if (m.ringGainEnd >= 0.0f) {
ringGain = fwMix(m.ringGain, m.ringGainEnd, w);
}
}
float3 h = c;
if (m.hotHalo != 1.0f) {
h = fwHotHaloColor(s, m, tau) * (b * norm);
}
if (m.haloTint > 0.0f) {
h = fwTintHalo(s, m, h);
}
q.drawn = true;
q.a = p - v * m.shutter;
q.b = p;
q.ra = r;
q.rb = r;
q.coreA = fwMix3(c, fwGray(fwMaxc(c)), coreWhite);
q.coreB = q.coreA;
q.haloA = h;
q.haloB = h;
q.haloGain = haloGain;
q.haloScale = m.haloScale;
q.ringGain = ringGain;
q.ringRadius = m.ringRadius;
q.ringWidth = m.ringWidth;
q.reachK = fwReachFor(haloGain, m.haloScale, ringGain, m.ringRadius, m.ringWidth);
q.capA = 1;
q.capB = 1;
if (m.flakeAmp > 0.0f) {
q = fwFlake(q, m.flakeAmp, m.flakeSpin, s.seed, 6u, tau);
}
return q;
}





struct FwRibbonSample {
float2 p;
float r;
float3 core;
float3 halo;
};
FW_FN float fwRibbonSpan(FwStar s, FwMaterial m, float tau) {
if (m.ribbonShrinkTo > 0.0f) {
return m.ribbonTau *
(1.0f - fwSmoothstep(m.ribbonShrinkFrom * s.life, m.ribbonShrinkTo * s.life, tau));
}
return m.ribbonTau;
}
FW_FN float2 fwRibbonWindow(FwStar s, FwMaterial m, float tau) {
return float2(min(tau, s.life), max(tau - fwRibbonSpan(s, m, tau), 0.0f));
}
FW_FN float2 fwRibbonPoint(FwStar s, FwMaterial m, float tau, float ts) {
float age = tau - ts;
float2 p = fwStarPosition(s, m, ts);
p.y += 0.5f * m.ribbonSag * age * age;
return p;
}
FW_FN FwRibbonSample fwRibbonSample(FwStar s, FwMaterial m, FwFrame f, float tau, float ts) {


float x = fwClamp01((tau - ts) / m.ribbonTau);
if (m.ribbonShrinkTo > 0.0f) {
x = fwClamp01((tau - ts) / max(fwRibbonSpan(s, m, tau), 1e-4f));
}
float taper = fw_pow(1.0f - x, m.ribbonTaperTail);
if (m.ribbonTaperHead > 0.0f) {
taper *= fwSmoothstep(0.0f, m.ribbonTaperHead, x);
}
float b = fwBurnEnvelope(s, m, ts) * m.ribbonGain * taper * fwKillFade(s, m, f.now);
float3 e = fwUnpackColor(s.colEmber);
float ew = m.ribbonEmber * fwSmoothstep(0.2f, 1.0f, x);
float3 c = fwMix3(fwStarColor(s, m, ts), m.trail, m.ribbonColorMix);
c = fwMix3(c, e, ew);
float2 rc = fwClampRadius(fwStarSize(s, m, ts) * m.ribbonWidth * taper, 1.0f / f.scale, 1.0f);
b *= rc.y;
c = c * b;
float3 h = c;
if (m.hotHalo != 1.0f) {
h = fwMix3(fwMix3(fwHotHaloColor(s, m, ts), m.trail, m.ribbonColorMix), e, ew) * b;
}
if (m.haloTint > 0.0f) {
h = fwTintHalo(s, m, h);
}
FwRibbonSample o;
o.p = fwRibbonPoint(s, m, tau, ts);
o.r = rc.x;
o.core = fwMix3(c, fwGray(fwMaxc(c)), m.ribbonCoreWhite);
o.halo = h;
return o;
}




FW_FN FwPrim fwShadeRibbon(FwStar s, FwMaterial m, FwFrame f, int i) {
FwPrim q = fwPrimNone();
int n = m.ribbonPieces;
if (n <= 0 || i < 0 || i >= n) {
return q;
}
float tau = f.now - s.t0;
if (tau < 0.0f) {
return q;
}
float2 win = fwRibbonWindow(s, m, tau);
float tNew = win.x;
float tOld = win.y;
if (!(tNew > tOld + 1e-4f)) {
return q;
}
float stepT = (tNew - tOld) / float(n);
FwRibbonSample sa = fwRibbonSample(s, m, f, tau, tNew - float(i + 1) * stepT);
FwRibbonSample sb = fwRibbonSample(s, m, f, tau, tNew - float(i) * stepT);
if (fwMaxc(sa.halo) <= 0.0f && fwMaxc(sb.halo) <= 0.0f) {
return q;
}
float2 ab = sb.p - sa.p;
if (dot(ab, ab) < 1e-8f) {
return q;
}
float2 u = fwNormalizeOr(ab, float2(0.0f, -1.0f));
q.na = u;
q.nb = u;
if (i + 1 < n) {
float2 uo = fwNormalizeOr(sa.p - fwRibbonPoint(s, m, tau, tNew - float(i + 2) * stepT), u);
q.na = fwNormalizeOr(uo + u, u);
}
if (i > 0) {
float2 un = fwNormalizeOr(fwRibbonPoint(s, m, tau, tNew - float(i - 1) * stepT) - sb.p, u);
q.nb = fwNormalizeOr(u + un, u);
}
q.drawn = true;
q.a = sa.p;
q.b = sb.p;
q.ra = sa.r;
q.rb = sb.r;
q.coreA = sa.core;
q.coreB = sb.core;
q.haloA = sa.halo;
q.haloB = sb.halo;
q.haloGain = m.ribbonHaloGain;
q.haloScale = m.ribbonHaloScale;
q.ringGain = 0.0f;
q.reachK = fwReachFor(m.ribbonHaloGain, m.ribbonHaloScale, 0.0f, 0.0f, 0.0f);


q.capA = i == n - 1 ? 1 : 0;
q.capB = i == 0 ? 1 : 0;
return q;
}


struct FwSlotBirth {
bool ok;
float tb;
uint key;
};
FW_FN FwSlotBirth fwSlotBirth(FwStar s, FwMaterial m, int j, float tau) {
FwSlotBirth r;
r.ok = false;
r.tb = 0.0f;
r.key = 0u;
if (m.slotMode == FW_SLOTS_STREAM) {
float tA = m.slotFrom * s.life;
float tB = m.slotTo * s.life;
float tc = min(tau, tB);
if (tc < tA) {
return r;
}
int latest = int(floor((tc - tA) * m.slotRate));


int idx = latest - (latest + m.slots - j) % m.slots;
if (idx < 0) {
return r;
}
r.ok = true;
r.key = fwHash(s.seed + 0x632be5abu * uint(idx + 1));
r.tb = tA + float(idx) / m.slotRate;
if (m.slotBirthJitter > 0.0f) {


r.tb = tA + (float(idx) + m.slotBirthJitter * fwHash01(r.key, 9u)) / m.slotRate;
}
return r;
}
if (m.slotMode == FW_SLOTS_POPS) {
r.ok = true;
r.key = fwHash(s.seed + 0x85ebca77u * uint(j + 1));
float u = fwHash01(r.key, 1u);
if (m.slotWindowPow != 1.0f) {
u = fw_pow(u, m.slotWindowPow);
}
r.tb = m.slotFrom * s.life + m.slotWindow * u;
}
return r;
}

FW_FN float fwSlotSpan(FwMaterial m) {
return m.slotDelay + m.slotDelayJitter + fwPulseSpan(m.slotRise, m.slotHold, m.slotDecay);
}



FW_FN FwPrim fwShadeSlot(FwStar s, FwMaterial m, FwFrame f, int j) {
FwPrim q = fwPrimNone();
if (m.slotMode == FW_SLOTS_NONE || j < 0 || j >= m.slots) {
return q;
}
float tau = f.now - s.t0;
if (tau < 0.0f) {
return q;
}
FwSlotBirth birth = fwSlotBirth(s, m, j, tau);
if (!birth.ok) {
return q;
}
float tb = birth.tb;
uint key = birth.key;
float age = tau - tb;
float delay = m.slotDelay + m.slotDelayJitter * fwHash01(key, 2u);
float span = delay + fwPulseSpan(m.slotRise, m.slotHold, m.slotDecay);
if (age < 0.0f || age > span) {
return q;
}
float b = fwPulseBox(age - delay, f.dt, m.slotRise, m.slotHold, m.slotDecay) * m.slotGain *
fwKillFade(s, m, f.now);
if (m.slotMode == FW_SLOTS_STREAM) {
b *= fwMix(s.gain, fwBurnEnvelope(s, m, tb), m.slotUseParent);
} else {
b *= s.gain;
}
if (m.slotTwinkle > 0.0f) {
float hz = 4.0f + 5.0f * fwHash01(key, 3u);
float w = fw_pow(0.5f + 0.5f * sin(6.2831853f * (hz * age + fwHash01(key, 4u))), 6.0f);
b *= 1.0f + m.slotTwinkle * (w * 4.433f - 1.0f);
}
if (b <= 0.0f) {
return q;
}
float ang = 6.2831853f * fwHash01(key, 5u);
float2 dir = float2(cos(ang), sin(ang));
float2 pb = fwStarPosition(s, m, tb);
float2 u0 = fwStarVelocity(s, m, tb) * m.slotInherit +
dir * (m.slotSpeed * (0.35f + 0.65f * fwHash01(key, 6u)));
float2 vterm = float2(s.vterm.x, m.slotFall);
float2 off = dir * fwMix(m.slotRadiusMin, m.slotRadiusMax, fwHash01(key, 7u));
float2 p = pb + off + fwLinearPart(u0, vterm, m.slotTf, age);
float2 v = fwLinearVelocity(u0, vterm, m.slotTf, age);
float2 rc = fwClampRadius(
m.slotSize * (0.7f + 0.6f * fwHash01(key, 8u)) * (1.0f - 0.35f * fwClamp01(age / span)),
1.0f / f.scale, 2.0f);
float r = rc.x;
b *= rc.y;
float len = length(v) * m.shutter;
float3 c0 = m.slotColor;
if (m.slotColorFromStar > 0.0f) {
c0 = fwMix3(m.slotColor, fwUnpackColor(s.colAlt), m.slotColorFromStar);
}
float3 c = fwMix3(c0, m.slotColorEnd, fwClamp01(age / span)) *
(b * (2.0f * r) / (2.0f * r + len));
q.drawn = true;
q.a = p - v * m.shutter;
q.b = p;
q.ra = r;
q.rb = r;
q.coreA = fwMix3(c, fwGray(fwMaxc(c)), m.slotCoreWhite);
q.coreB = q.coreA;
q.haloA = c;
q.haloB = c;
q.haloGain = m.slotHaloGain;
q.haloScale = m.slotHaloScale;
q.ringGain = m.slotRingGain;
q.ringRadius = m.slotRingRadius;
q.ringWidth = m.slotRingWidth;
q.reachK = fwReachFor(m.slotHaloGain, m.slotHaloScale, m.slotRingGain, m.slotRingRadius, m.slotRingWidth);
q.capA = 1;
q.capB = 1;
if (m.slotFlakeAmp > 0.0f) {
q = fwFlake(q, m.slotFlakeAmp, m.flakeSpin, key, 10u, age);
}
return q;
}


FW_FN int fwStarMaterialIndex(FwStar s) {
return int(s.mat & FW_STAR_MAT_MASK);
}
FW_FN bool fwStarHasSlots(FwStar s, FwMaterial m) {
return m.slotMode != FW_SLOTS_NONE && (s.mat & FW_STAR_NO_SLOTS) == 0u;
}



FW_FN int fwPartCount(FwMaterial m) {
return 1 + m.ribbonPieces + (m.slotMode != FW_SLOTS_NONE ? m.slots : 0);
}
FW_FN int fwStarPartCount(FwStar s, FwMaterial m) {
return 1 + m.ribbonPieces + (fwStarHasSlots(s, m) ? m.slots : 0);
}
FW_FN FwPrim fwShadePart(FwStar s, FwMaterial m, FwFrame f, int part) {
if (part == 0) {
return fwShadeHead(s, m, f);
}
int k = part - 1;
if (k < m.ribbonPieces) {
return fwShadeRibbon(s, m, f, k);
}
if ((s.mat & FW_STAR_NO_SLOTS) != 0u) {
return fwPrimNone();
}
return fwShadeSlot(s, m, f, k - m.ribbonPieces);
}







FW_FN float2 fwQuadCorner(FwPrim q, int corner) {
float2 ab = q.b - q.a;
float len = length(ab);
float2 u = len > 1e-6f ? ab * (1.0f / len) : float2(1.0f, 0.0f);
float2 n = float2(-u.y, u.x);
float bigR = max(q.ra, q.rb) * q.reachK;
float side = corner == 1 || corner == 3 ? bigR : -bigR;
if (corner < 2) {
float sa = -bigR;
if (q.capA == 0) {
float k = dot(n, q.na) / max(dot(u, q.na), 1e-3f);
sa = min(0.5f * len, max(-bigR, -side * k));
}
return q.a + u * sa + n * side;
}
float sb = bigR;
if (q.capB == 0) {
float k = dot(n, q.nb) / max(dot(u, q.nb), 1e-3f);
sb = min(bigR, max(-0.5f * len, -side * k));
}
return q.b + u * sb + n * side;
}





FW_FN float fwPulseVisibleSpan(FwStar s, FwMaterial m) {
float3 hc = m.hot;
float c = max(max(fwMaxc(fwUnpackColor(s.colMain)), fwMaxc(fwUnpackColor(s.colAlt))),
max(fwMaxc(fwUnpackColor(s.colEmber)), fwMaxc(hc)));
float peak = s.gain * m.headGain * c * (1.0f + max(m.haloGain, 0.0f) + max(m.ringGain, 0.0f)) *
(1.0f + max(m.flickerDepth, 0.0f)) * (1.0f + 3.433f * max(m.twinkleDepth, 0.0f)) *
(1.0f + max(m.strobeDepth, 0.0f) * (1.0f / max(m.strobeDuty, 0.05f) - 1.0f));
float n = max(1.0f, log(max(peak, 1e-30f) / 3e-4f));
return m.pulseRise + m.pulseHold + n * m.pulseDecay;
}






FW_FN float fwStarEnd(FwStar s, FwMaterial m) {
float end = s.life;
if (m.pulseDecay > 0.0f) {
end = min(end, fwPulseVisibleSpan(s, m));
}
if (m.ribbonPieces > 0) {
float ribbonEnd = s.life + m.ribbonTau;
if (m.ribbonShrinkTo > 0.0f) {
ribbonEnd = min(ribbonEnd, max(s.life, m.ribbonShrinkTo * s.life));
}
end = max(end, ribbonEnd);
}
if (!fwStarHasSlots(s, m)) {
return s.t0 + end;
}
if (m.slotMode == FW_SLOTS_STREAM) {
float late = m.slotBirthJitter > 0.0f ? m.slotBirthJitter / m.slotRate : 0.0f;
end = max(end, m.slotTo * s.life + late + fwSlotSpan(m));
} else if (m.slotMode == FW_SLOTS_POPS) {
end = max(end, m.slotFrom * s.life + m.slotWindow + fwSlotSpan(m));
}
return s.t0 + end;
}







struct FwLight {
bool lit;
float3 c;
};
FW_FN FwLight fwSpriteLight(FwPrim q, float2 p) {
FwLight o;
o.lit = false;
o.c = float3(0.0f, 0.0f, 0.0f);


if ((q.capA == 0 && dot(p - q.a, q.na) < 0.0f) || (q.capB == 0 && dot(p - q.b, q.nb) >= 0.0f)) {
return o;
}
float2 ab = q.b - q.a;
float len2 = dot(ab, ab);
float t = len2 > 1e-8f ? fwClamp01(dot(p - q.a, ab) / len2) : 0.0f;
float d = length(p - (q.a + ab * t));
float r = q.ra + (q.rb - q.ra) * t;
float reach = r * q.reachK;
if (d >= reach) {
return o;
}
float x = d / r;
float w = d / reach;
w = w * w;
w = 1.0f - w * w;
w *= w;
float hx = x / q.haloScale;
float halo = q.haloGain * exp(-hx * hx);
if (q.ringGain > 0.0f) {
float rx = (x - q.ringRadius) / q.ringWidth;
halo += q.ringGain * exp(-rx * rx);
}
float core = exp(-x * x);
if (q.flakeAmp > 0.0f) {



float2 z = (p - (q.a + ab * t)) * (1.0f / max(d, 1e-6f));
float2 z2 = float2(z.x * z.x - z.y * z.y, 2.0f * z.x * z.y);
float2 z3 = float2(z2.x * z.x - z2.y * z.y, z2.x * z.y + z2.y * z.x);
float2 z5 = float2(z3.x * z2.x - z3.y * z2.y, z3.x * z2.y + z3.y * z2.x);
float shape = dot(q.flakeK2, z2) + dot(q.flakeK3, z3) + dot(q.flakeK5, z5);
float xf = x / max(0.25f, 1.0f + q.flakeAmp * shape);
float xf2 = xf * xf;
core = exp(-xf2 * xf2);
}
o.lit = true;
o.c = (fwMix3(q.coreA, q.coreB, t) * core + fwMix3(q.haloA, q.haloB, t) * halo) * w;
return o;
}




struct FwPixel {
float r FW_DEFAULT(0.0f);
float g FW_DEFAULT(0.0f);
float b FW_DEFAULT(0.0f);
float a FW_DEFAULT(0.0f);
};


FW_FN float fwDitherNoise(uint x, uint y, uint frame) {
uint h = fwHash(x * 73856093u ^ y * 19349663u ^ frame * 83492791u);
return float(h >> 8u) * (1.0f / 16777216.0f) - 0.5f;
}







FW_FN float3 fwToneMap(float3 hdr, float exposure, float headroom) {
float m = fwMaxc(hdr) * exposure;
if (m <= 0.0f) {
return fwGray(0.0f);
}
float hot = fwSmoothstep(1.5f, 6.0f, m);
float peak = (1.0f - exp(-m)) + (headroom - 1.0f) * hot;
float3 c = hdr * (exposure * peak / max(m, 1e-6f));
return fwMix3(c, fwGray(peak), 0.6f * hot);
}




FW_FN float fwCoverAlpha(float m, float k) {
return min(1.0f, m * (k + (1.0f - k) * m * m));
}







FW_FN FwPixel fwResolvePixel(float3 hdr, FwFrame f, float noise) {
FwPixel p;
p.r = 0.0f;
p.g = 0.0f;
p.b = 0.0f;
p.a = 0.0f;
if (fwMaxc(hdr) * f.exposure <= 0.0f) {
return p;
}
float3 c = fwToneMap(hdr, f.exposure, 1.0f);
p.r = fwLinearToSrgb(c.r);
p.g = fwLinearToSrgb(c.g);
p.b = fwLinearToSrgb(c.b);
float top = max(p.r, max(p.g, p.b));

float amp = min(1.0f, top * 255.0f) / 255.0f;
p.r = fwClamp01(p.r + noise * amp);
p.g = fwClamp01(p.g + noise * amp);
p.b = fwClamp01(p.b + noise * amp);
p.a = fwCoverAlpha(max(p.r, max(p.g, p.b)), f.occlusion);
return p;
}





FW_FN float fwMaxHeadroom() {
return 2.5f;
}
FW_FN float fwHdrHeadroom(float display, float cap) {
if (cap <= 0.0f) {
return 1.0f;
}
return max(1.0f, min(display, min(cap, fwMaxHeadroom())));
}


FW_FN float fwHeadroomEase(float h, float target, float dt) {
return target + (h - target) * exp(-max(0.0f, dt) / 0.25f);
}









FW_FN FwPixel fwResolvePixelHdr(float3 hdr, FwFrame f) {
FwPixel p;
p.r = 0.0f;
p.g = 0.0f;
p.b = 0.0f;
p.a = 0.0f;
if (fwMaxc(hdr) * f.exposure <= 0.0f) {
return p;
}
float3 c = fwToneMap(hdr, f.exposure, max(1.0f, f.headroom));
p.r = c.r;
p.g = c.g;
p.b = c.b;
p.a = fwCoverAlpha(fwLinearToSrgb(fwMaxc(c)), f.occlusion);
return p;
}




FW_FN float3 fwOverWhite(float3 hdr, float exposure, float headroom) {
if (fwMaxc(hdr) * exposure <= 1.5f) {
return fwGray(0.0f);
}
float3 hi = fwToneMap(hdr, exposure, max(1.0f, headroom));
float3 lo = fwToneMap(hdr, exposure, 1.0f);
return float3(max(0.0f, hi.r - lo.r), max(0.0f, hi.g - lo.g), max(0.0f, hi.b - lo.b));
}





FW_FN FwPixel fwResolvePixelOverWhite(float3 hdr, FwFrame f) {
float3 e = fwOverWhite(hdr, f.exposure, f.headroom);
FwPixel p;
p.r = e.r;
p.g = e.g;
p.b = e.b;
p.a = 0.0f;
return p;
}




FW_FN float fwSpamHeatDecay(float age) {
return exp(-max(0.0f, age) / 0.8f);
}


FW_FN float fwSpamHeatTap(float heat, float sinceLastTap) {
return min(4.0f, heat * fwSpamHeatDecay(sinceLastTap) + 1.0f);
}


FW_FN float fwSpamLevel(float heat) {
return fwClamp01((heat - 1.5f) / 2.5f);
}

#endif
@msgr_quicksnap_fireworks_prelude.glsl








precision highp float;
precision highp int;

#define FW_FN
#define FW_DEFAULT(x)
#define float2 vec2
#define float3 vec3
#define float4 vec4
#define uint4 uvec4

float fw_asfloat(uint u) { return uintBitsToFloat(u); }
uint fw_asuint(float f) { return floatBitsToUint(f); }

float fw_pow(float x, float y) { return y == 0.0f ? 1.0f : pow(x, y); }
@msgr_quicksnap_fireworks_resolve_frag.glsl







uniform highp sampler2D uHdr;
uniform vec4 uFrame0;
uniform vec4 uFrame1;
uniform uint uFrameIndex;
layout(location = 0) out vec4 oColor;

#ifdef FW_HDR_OUTPUT

const mat3 SRGB_TO_DISPLAY_P3 =
mat3(0.8225f, 0.0332f, 0.0171f, 0.1774f, 0.9669f, 0.0724f, 0.0f, 0.0f, 0.9108f);
#endif

void main() {
FwFrameGpu fg;
fg.r0 = uFrame0;
fg.r1 = uFrame1;
FwFrame f = fwUnpackFrame(fg);

#ifdef FW_TOP_ROW_FIRST
ivec2 px = ivec2(gl_FragCoord.x, float(textureSize(uHdr, 0).y) - gl_FragCoord.y);
#else
ivec2 px = ivec2(gl_FragCoord.xy);
#endif
vec3 hdr = texelFetch(uHdr, px, 0).rgb;
#ifdef FW_HDR_OUTPUT




float headroom = max(1.0f, f.headroom);
FwPixel p;
p.r = 0.0f;
p.g = 0.0f;
p.b = 0.0f;
p.a = 0.0f;
if (fwMaxc(hdr) * f.exposure > 0.0f) {
vec3 c = fwToneMap(hdr, f.exposure, headroom);
vec3 p3 = SRGB_TO_DISPLAY_P3 * c / headroom;
vec3 e = vec3(fwLinearToSrgb(p3.r), fwLinearToSrgb(p3.g), fwLinearToSrgb(p3.b));

float amp = min(1.0f, fwMaxc(e) * 255.0f) / 255.0f;
e = clamp(e + fwDitherNoise(uint(px.x), uint(px.y), uFrameIndex) * amp, 0.0f, 1.0f);
p.r = e.r;
p.g = e.g;
p.b = e.b;
p.a = fwCoverAlpha(fwLinearToSrgb(fwMaxc(c)), f.occlusion);
}
#else
FwPixel p = fwResolvePixel(hdr, f, fwDitherNoise(uint(px.x), uint(px.y), uFrameIndex));
#endif
oColor = vec4(p.r, p.g, p.b, p.a);
}
@msgr_quicksnap_fireworks_resolve_vert.glsl


void main() {
vec2 corner = vec2(float((gl_VertexID & 1) * 4), float((gl_VertexID & 2) * 2));
gl_Position = vec4(corner - vec2(1.0f, 1.0f), 0.0f, 1.0f);
}
@msgr_quicksnap_fireworks_shade_frag.glsl


precision mediump float;
out vec4 oUnused;

void main() {
oUnused = vec4(0.0f);
}
@msgr_quicksnap_fireworks_shade_model.glsl




uniform highp usampler2D uMaterials;
#define FWMROW(mi, row) texelFetch(uMaterials, ivec2(row, mi), 0)
#define FWM_motion(mi) (int(FWMROW(mi, 0).x))
#define FWM_fadeIn(mi) (fw_asfloat(FWMROW(mi, 0).y))
#define FWM_igniteGain(mi) (fw_asfloat(FWMROW(mi, 0).z))
#define FWM_igniteTime(mi) (fw_asfloat(FWMROW(mi, 0).w))
#define FWM_sustainEnd(mi) (fw_asfloat(FWMROW(mi, 1).x))
#define FWM_fadeFrom(mi) (fw_asfloat(FWMROW(mi, 1).y))
#define FWM_fadePow(mi) (fw_asfloat(FWMROW(mi, 1).z))
#define FWM_pulseRise(mi) (fw_asfloat(FWMROW(mi, 1).w))
#define FWM_pulseHold(mi) (fw_asfloat(FWMROW(mi, 2).x))
#define FWM_pulseDecay(mi) (fw_asfloat(FWMROW(mi, 2).y))
#define FWM_flickerDepth(mi) (fw_asfloat(FWMROW(mi, 2).z))
#define FWM_flickerHz(mi) (fw_asfloat(FWMROW(mi, 2).w))
#define FWM_twinkleDepth(mi) (fw_asfloat(FWMROW(mi, 3).x))
#define FWM_twinkleHzMin(mi) (fw_asfloat(FWMROW(mi, 3).y))
#define FWM_twinkleHzMax(mi) (fw_asfloat(FWMROW(mi, 3).z))
#define FWM_strobeDepth(mi) (fw_asfloat(FWMROW(mi, 3).w))
#define FWM_strobeHz(mi) (fw_asfloat(FWMROW(mi, 4).x))
#define FWM_strobeDuty(mi) (fw_asfloat(FWMROW(mi, 4).y))
#define FWM_strobeFrom(mi) (fw_asfloat(FWMROW(mi, 4).z))
#define FWM_hot(mi) (float3(fw_asfloat(FWMROW(mi, 4).w), fw_asfloat(FWMROW(mi, 5).x), fw_asfloat(FWMROW(mi, 5).y)))
#define FWM_hotTime(mi) (fw_asfloat(FWMROW(mi, 5).z))
#define FWM_altAt(mi) (fw_asfloat(FWMROW(mi, 5).w))
#define FWM_altWidth(mi) (fw_asfloat(FWMROW(mi, 6).x))
#define FWM_altStagger(mi) (float2(fw_asfloat(FWMROW(mi, 6).y), fw_asfloat(FWMROW(mi, 6).z)))
#define FWM_altJitter(mi) (fw_asfloat(FWMROW(mi, 6).w))
#define FWM_emberFrom(mi) (fw_asfloat(FWMROW(mi, 7).x))
#define FWM_headGain(mi) (fw_asfloat(FWMROW(mi, 7).y))
#define FWM_coreWhite(mi) (fw_asfloat(FWMROW(mi, 7).z))
#define FWM_haloGain(mi) (fw_asfloat(FWMROW(mi, 7).w))
#define FWM_haloScale(mi) (fw_asfloat(FWMROW(mi, 8).x))
#define FWM_ringGain(mi) (fw_asfloat(FWMROW(mi, 8).y))
#define FWM_ringRadius(mi) (fw_asfloat(FWMROW(mi, 8).z))
#define FWM_ringWidth(mi) (fw_asfloat(FWMROW(mi, 8).w))
#define FWM_shutter(mi) (fw_asfloat(FWMROW(mi, 9).x))
#define FWM_sizeEnd(mi) (fw_asfloat(FWMROW(mi, 9).y))
#define FWM_sizeTime(mi) (fw_asfloat(FWMROW(mi, 9).z))
#define FWM_swell(mi) (fw_asfloat(FWMROW(mi, 9).w))
#define FWM_darkBeat(mi) (fw_asfloat(FWMROW(mi, 10).x))
#define FWM_ribbonPieces(mi) (int(FWMROW(mi, 10).y))
#define FWM_ribbonTau(mi) (fw_asfloat(FWMROW(mi, 10).z))
#define FWM_ribbonGain(mi) (fw_asfloat(FWMROW(mi, 10).w))
#define FWM_ribbonWidth(mi) (fw_asfloat(FWMROW(mi, 11).x))
#define FWM_ribbonTaperTail(mi) (fw_asfloat(FWMROW(mi, 11).y))
#define FWM_ribbonTaperHead(mi) (fw_asfloat(FWMROW(mi, 11).z))
#define FWM_ribbonSag(mi) (fw_asfloat(FWMROW(mi, 11).w))
#define FWM_ribbonColorMix(mi) (fw_asfloat(FWMROW(mi, 12).x))
#define FWM_ribbonEmber(mi) (fw_asfloat(FWMROW(mi, 12).y))
#define FWM_ribbonCoreWhite(mi) (fw_asfloat(FWMROW(mi, 12).z))
#define FWM_ribbonHaloGain(mi) (fw_asfloat(FWMROW(mi, 12).w))
#define FWM_ribbonHaloScale(mi) (fw_asfloat(FWMROW(mi, 13).x))
#define FWM_trail(mi) (float3(fw_asfloat(FWMROW(mi, 13).y), fw_asfloat(FWMROW(mi, 13).z), fw_asfloat(FWMROW(mi, 13).w)))
#define FWM_slotMode(mi) (int(FWMROW(mi, 14).x))
#define FWM_slots(mi) (int(FWMROW(mi, 14).y))
#define FWM_slotRate(mi) (fw_asfloat(FWMROW(mi, 14).z))
#define FWM_slotFrom(mi) (fw_asfloat(FWMROW(mi, 14).w))
#define FWM_slotTo(mi) (fw_asfloat(FWMROW(mi, 15).x))
#define FWM_slotWindow(mi) (fw_asfloat(FWMROW(mi, 15).y))
#define FWM_slotDelay(mi) (fw_asfloat(FWMROW(mi, 15).z))
#define FWM_slotDelayJitter(mi) (fw_asfloat(FWMROW(mi, 15).w))
#define FWM_slotRise(mi) (fw_asfloat(FWMROW(mi, 16).x))
#define FWM_slotHold(mi) (fw_asfloat(FWMROW(mi, 16).y))
#define FWM_slotDecay(mi) (fw_asfloat(FWMROW(mi, 16).z))
#define FWM_slotSize(mi) (fw_asfloat(FWMROW(mi, 16).w))
#define FWM_slotGain(mi) (fw_asfloat(FWMROW(mi, 17).x))
#define FWM_slotCoreWhite(mi) (fw_asfloat(FWMROW(mi, 17).y))
#define FWM_slotHaloGain(mi) (fw_asfloat(FWMROW(mi, 17).z))
#define FWM_slotHaloScale(mi) (fw_asfloat(FWMROW(mi, 17).w))
#define FWM_slotRingGain(mi) (fw_asfloat(FWMROW(mi, 18).x))
#define FWM_slotSpeed(mi) (fw_asfloat(FWMROW(mi, 18).y))
#define FWM_slotInherit(mi) (fw_asfloat(FWMROW(mi, 18).z))
#define FWM_slotFall(mi) (fw_asfloat(FWMROW(mi, 18).w))
#define FWM_slotTf(mi) (fw_asfloat(FWMROW(mi, 19).x))
#define FWM_slotRadiusMin(mi) (fw_asfloat(FWMROW(mi, 19).y))
#define FWM_slotRadiusMax(mi) (fw_asfloat(FWMROW(mi, 19).z))
#define FWM_slotTwinkle(mi) (fw_asfloat(FWMROW(mi, 19).w))
#define FWM_slotUseParent(mi) (fw_asfloat(FWMROW(mi, 20).x))
#define FWM_slotColor(mi) (float3(fw_asfloat(FWMROW(mi, 20).y), fw_asfloat(FWMROW(mi, 20).z), fw_asfloat(FWMROW(mi, 20).w)))
#define FWM_slotColorEnd(mi) (float3(fw_asfloat(FWMROW(mi, 21).x), fw_asfloat(FWMROW(mi, 21).y), fw_asfloat(FWMROW(mi, 21).z)))
#define FWM_killAt(mi) (fw_asfloat(FWMROW(mi, 21).w))
#define FWM_hotHalo(mi) (fw_asfloat(FWMROW(mi, 22).x))
#define FWM_haloTint(mi) (fw_asfloat(FWMROW(mi, 22).y))
#define FWM_styleFrom(mi) (fw_asfloat(FWMROW(mi, 22).z))
#define FWM_styleTo(mi) (fw_asfloat(FWMROW(mi, 22).w))
#define FWM_haloGainEnd(mi) (fw_asfloat(FWMROW(mi, 23).x))
#define FWM_coreWhiteEnd(mi) (fw_asfloat(FWMROW(mi, 23).y))
#define FWM_ringGainEnd(mi) (fw_asfloat(FWMROW(mi, 23).z))
#define FWM_reliteAt(mi) (fw_asfloat(FWMROW(mi, 23).w))
#define FWM_reliteGain(mi) (fw_asfloat(FWMROW(mi, 24).x))
#define FWM_reliteWidth(mi) (fw_asfloat(FWMROW(mi, 24).y))
#define FWM_ribbonShrinkFrom(mi) (fw_asfloat(FWMROW(mi, 24).z))
#define FWM_ribbonShrinkTo(mi) (fw_asfloat(FWMROW(mi, 24).w))
#define FWM_flakeAmp(mi) (fw_asfloat(FWMROW(mi, 25).x))
#define FWM_flakeSpin(mi) (fw_asfloat(FWMROW(mi, 25).y))
#define FWM_slotFlakeAmp(mi) (fw_asfloat(FWMROW(mi, 25).z))
#define FWM_slotColorFromStar(mi) (fw_asfloat(FWMROW(mi, 25).w))
#define FWM_slotWindowPow(mi) (fw_asfloat(FWMROW(mi, 26).x))
#define FWM_slotBirthJitter(mi) (fw_asfloat(FWMROW(mi, 26).y))
#define FWM_slotRingRadius(mi) (fw_asfloat(FWMROW(mi, 26).z))
#define FWM_slotRingWidth(mi) (fw_asfloat(FWMROW(mi, 26).w))

























#ifndef FW_MODEL_H
#define FW_MODEL_H

#define FW_MOTION_BURST 0
#define FW_MOTION_ROCKET 1
#define FW_SLOTS_NONE 0
#define FW_SLOTS_STREAM 1
#define FW_SLOTS_POPS 2


#define FW_STAR_MAT_MASK 0xffffu
#define FW_STAR_NO_SLOTS 0x10000u



struct FwStar {
float t0 FW_DEFAULT(0.0f);
float life FW_DEFAULT(1.0f);
float2 o FW_DEFAULT(float2(0.0f, 0.0f));
float2 d FW_DEFAULT(float2(0.0f, 0.0f));
float v0 FW_DEFAULT(0.0f);
float k FW_DEFAULT(0.01f);
float2 u0 FW_DEFAULT(float2(0.0f, 0.0f));
float2 vterm FW_DEFAULT(float2(0.0f, 0.0f));
float tf FW_DEFAULT(0.5f);
float size FW_DEFAULT(1.5f);
float gain FW_DEFAULT(1.0f);
uint seed FW_DEFAULT(0u);
uint colMain FW_DEFAULT(0xffffffu);
uint colAlt FW_DEFAULT(0xffffffu);
uint colEmber FW_DEFAULT(0xffffffu);
uint mat FW_DEFAULT(0u);
};


struct FwMaterial {
int motion FW_DEFAULT(FW_MOTION_BURST);
float fadeIn FW_DEFAULT(0.03f);
float igniteGain FW_DEFAULT(2.5f);
float igniteTime FW_DEFAULT(0.08f);
float sustainEnd FW_DEFAULT(0.8f);
float fadeFrom FW_DEFAULT(0.75f);
float fadePow FW_DEFAULT(2.0f);
float pulseRise FW_DEFAULT(0.0f);
float pulseHold FW_DEFAULT(0.0f);
float pulseDecay FW_DEFAULT(0.0f);
float flickerDepth FW_DEFAULT(0.12f);
float flickerHz FW_DEFAULT(18.0f);
float twinkleDepth FW_DEFAULT(0.0f);
float twinkleHzMin FW_DEFAULT(3.0f);
float twinkleHzMax FW_DEFAULT(7.0f);
float strobeDepth FW_DEFAULT(0.0f);
float strobeHz FW_DEFAULT(10.0f);
float strobeDuty FW_DEFAULT(0.3f);
float strobeFrom FW_DEFAULT(0.3f);
float3 hot FW_DEFAULT(float3(1.0f, 0.92f, 0.81f));
float hotTime FW_DEFAULT(0.08f);
float altAt FW_DEFAULT(2.0f);
float altWidth FW_DEFAULT(0.1f);
float2 altStagger FW_DEFAULT(float2(0.0f, 0.0f));
float altJitter FW_DEFAULT(0.03f);
float emberFrom FW_DEFAULT(0.7f);
float headGain FW_DEFAULT(1.0f);
float coreWhite FW_DEFAULT(0.55f);
float haloGain FW_DEFAULT(0.25f);
float haloScale FW_DEFAULT(4.0f);
float ringGain FW_DEFAULT(0.0f);
float ringRadius FW_DEFAULT(2.2f);
float ringWidth FW_DEFAULT(0.6f);
float shutter FW_DEFAULT(1.0f / 60.0f);
float sizeEnd FW_DEFAULT(1.0f);
float sizeTime FW_DEFAULT(0.0f);
float swell FW_DEFAULT(0.0f);
float darkBeat FW_DEFAULT(0.0f);
int ribbonPieces FW_DEFAULT(0);
float ribbonTau FW_DEFAULT(0.3f);
float ribbonGain FW_DEFAULT(0.35f);
float ribbonWidth FW_DEFAULT(0.6f);
float ribbonTaperTail FW_DEFAULT(1.5f);
float ribbonTaperHead FW_DEFAULT(0.0f);
float ribbonSag FW_DEFAULT(0.0f);
float ribbonColorMix FW_DEFAULT(0.0f);
float ribbonEmber FW_DEFAULT(0.5f);
float ribbonCoreWhite FW_DEFAULT(0.3f);
float ribbonHaloGain FW_DEFAULT(0.12f);
float ribbonHaloScale FW_DEFAULT(2.5f);
float3 trail FW_DEFAULT(float3(1.0f, 0.71f, 0.28f));
int slotMode FW_DEFAULT(FW_SLOTS_NONE);
int slots FW_DEFAULT(0);
float slotRate FW_DEFAULT(40.0f);
float slotFrom FW_DEFAULT(0.0f);
float slotTo FW_DEFAULT(1.0f);
float slotWindow FW_DEFAULT(0.0f);
float slotDelay FW_DEFAULT(0.0f);
float slotDelayJitter FW_DEFAULT(0.0f);
float slotRise FW_DEFAULT(0.01f);
float slotHold FW_DEFAULT(0.04f);
float slotDecay FW_DEFAULT(0.1f);
float slotSize FW_DEFAULT(0.6f);
float slotGain FW_DEFAULT(1.0f);
float slotCoreWhite FW_DEFAULT(0.7f);
float slotHaloGain FW_DEFAULT(0.15f);
float slotHaloScale FW_DEFAULT(2.5f);
float slotRingGain FW_DEFAULT(0.0f);
float slotSpeed FW_DEFAULT(15.0f);
float slotInherit FW_DEFAULT(0.15f);
float slotFall FW_DEFAULT(30.0f);
float slotTf FW_DEFAULT(0.4f);
float slotRadiusMin FW_DEFAULT(0.0f);
float slotRadiusMax FW_DEFAULT(0.0f);
float slotTwinkle FW_DEFAULT(0.0f);
float slotUseParent FW_DEFAULT(1.0f);
float3 slotColor FW_DEFAULT(float3(1.0f, 0.9f, 0.7f));
float3 slotColorEnd FW_DEFAULT(float3(1.0f, 0.45f, 0.1f));
float killAt FW_DEFAULT(1e9f);
float hotHalo FW_DEFAULT(1.0f);
float haloTint FW_DEFAULT(0.0f);
float styleFrom FW_DEFAULT(0.0f);
float styleTo FW_DEFAULT(1.0f);
float haloGainEnd FW_DEFAULT(-1.0f);
float coreWhiteEnd FW_DEFAULT(-1.0f);
float ringGainEnd FW_DEFAULT(-1.0f);
float reliteAt FW_DEFAULT(0.5f);
float reliteGain FW_DEFAULT(0.0f);
float reliteWidth FW_DEFAULT(0.1f);
float ribbonShrinkFrom FW_DEFAULT(0.0f);
float ribbonShrinkTo FW_DEFAULT(0.0f);
float flakeAmp FW_DEFAULT(0.0f);
float flakeSpin FW_DEFAULT(4.0f);
float slotFlakeAmp FW_DEFAULT(0.0f);
float slotColorFromStar FW_DEFAULT(0.0f);
float slotWindowPow FW_DEFAULT(1.0f);
float slotBirthJitter FW_DEFAULT(0.0f);
float slotRingRadius FW_DEFAULT(2.2f);
float slotRingWidth FW_DEFAULT(0.6f);
};


struct FwFrame {
float now FW_DEFAULT(0.0f);
float dt FW_DEFAULT(1.0f / 60.0f);
float scale FW_DEFAULT(3.0f);
float exposure FW_DEFAULT(1.0f);
float occlusion FW_DEFAULT(0.0f);
float headroom FW_DEFAULT(1.0f);
float reserved6 FW_DEFAULT(0.0f);
};


struct FwStarGpu {
uint4 r0, r1, r2, r3, r4;
};

struct FwMaterialGpu {
uint4 r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26;
};

struct FwFrameGpu {
float4 r0, r1;
};


FW_FN FwStar fwUnpackStar(FwStarGpu g) {
FwStar s;
s.t0 = fw_asfloat(g.r0.x);
s.life = fw_asfloat(g.r0.y);
s.o = float2(fw_asfloat(g.r0.z), fw_asfloat(g.r0.w));
s.d = float2(fw_asfloat(g.r1.x), fw_asfloat(g.r1.y));
s.v0 = fw_asfloat(g.r1.z);
s.k = fw_asfloat(g.r1.w);
s.u0 = float2(fw_asfloat(g.r2.x), fw_asfloat(g.r2.y));
s.vterm = float2(fw_asfloat(g.r2.z), fw_asfloat(g.r2.w));
s.tf = fw_asfloat(g.r3.x);
s.size = fw_asfloat(g.r3.y);
s.gain = fw_asfloat(g.r3.z);
s.seed = g.r3.w;
s.colMain = g.r4.x;
s.colAlt = g.r4.y;
s.colEmber = g.r4.z;
s.mat = g.r4.w;
return s;
}


FW_FN FwMaterial fwUnpackMaterial(FwMaterialGpu g) {
FwMaterial s;
s.motion = int(g.r0.x);
s.fadeIn = fw_asfloat(g.r0.y);
s.igniteGain = fw_asfloat(g.r0.z);
s.igniteTime = fw_asfloat(g.r0.w);
s.sustainEnd = fw_asfloat(g.r1.x);
s.fadeFrom = fw_asfloat(g.r1.y);
s.fadePow = fw_asfloat(g.r1.z);
s.pulseRise = fw_asfloat(g.r1.w);
s.pulseHold = fw_asfloat(g.r2.x);
s.pulseDecay = fw_asfloat(g.r2.y);
s.flickerDepth = fw_asfloat(g.r2.z);
s.flickerHz = fw_asfloat(g.r2.w);
s.twinkleDepth = fw_asfloat(g.r3.x);
s.twinkleHzMin = fw_asfloat(g.r3.y);
s.twinkleHzMax = fw_asfloat(g.r3.z);
s.strobeDepth = fw_asfloat(g.r3.w);
s.strobeHz = fw_asfloat(g.r4.x);
s.strobeDuty = fw_asfloat(g.r4.y);
s.strobeFrom = fw_asfloat(g.r4.z);
s.hot = float3(fw_asfloat(g.r4.w), fw_asfloat(g.r5.x), fw_asfloat(g.r5.y));
s.hotTime = fw_asfloat(g.r5.z);
s.altAt = fw_asfloat(g.r5.w);
s.altWidth = fw_asfloat(g.r6.x);
s.altStagger = float2(fw_asfloat(g.r6.y), fw_asfloat(g.r6.z));
s.altJitter = fw_asfloat(g.r6.w);
s.emberFrom = fw_asfloat(g.r7.x);
s.headGain = fw_asfloat(g.r7.y);
s.coreWhite = fw_asfloat(g.r7.z);
s.haloGain = fw_asfloat(g.r7.w);
s.haloScale = fw_asfloat(g.r8.x);
s.ringGain = fw_asfloat(g.r8.y);
s.ringRadius = fw_asfloat(g.r8.z);
s.ringWidth = fw_asfloat(g.r8.w);
s.shutter = fw_asfloat(g.r9.x);
s.sizeEnd = fw_asfloat(g.r9.y);
s.sizeTime = fw_asfloat(g.r9.z);
s.swell = fw_asfloat(g.r9.w);
s.darkBeat = fw_asfloat(g.r10.x);
s.ribbonPieces = int(g.r10.y);
s.ribbonTau = fw_asfloat(g.r10.z);
s.ribbonGain = fw_asfloat(g.r10.w);
s.ribbonWidth = fw_asfloat(g.r11.x);
s.ribbonTaperTail = fw_asfloat(g.r11.y);
s.ribbonTaperHead = fw_asfloat(g.r11.z);
s.ribbonSag = fw_asfloat(g.r11.w);
s.ribbonColorMix = fw_asfloat(g.r12.x);
s.ribbonEmber = fw_asfloat(g.r12.y);
s.ribbonCoreWhite = fw_asfloat(g.r12.z);
s.ribbonHaloGain = fw_asfloat(g.r12.w);
s.ribbonHaloScale = fw_asfloat(g.r13.x);
s.trail = float3(fw_asfloat(g.r13.y), fw_asfloat(g.r13.z), fw_asfloat(g.r13.w));
s.slotMode = int(g.r14.x);
s.slots = int(g.r14.y);
s.slotRate = fw_asfloat(g.r14.z);
s.slotFrom = fw_asfloat(g.r14.w);
s.slotTo = fw_asfloat(g.r15.x);
s.slotWindow = fw_asfloat(g.r15.y);
s.slotDelay = fw_asfloat(g.r15.z);
s.slotDelayJitter = fw_asfloat(g.r15.w);
s.slotRise = fw_asfloat(g.r16.x);
s.slotHold = fw_asfloat(g.r16.y);
s.slotDecay = fw_asfloat(g.r16.z);
s.slotSize = fw_asfloat(g.r16.w);
s.slotGain = fw_asfloat(g.r17.x);
s.slotCoreWhite = fw_asfloat(g.r17.y);
s.slotHaloGain = fw_asfloat(g.r17.z);
s.slotHaloScale = fw_asfloat(g.r17.w);
s.slotRingGain = fw_asfloat(g.r18.x);
s.slotSpeed = fw_asfloat(g.r18.y);
s.slotInherit = fw_asfloat(g.r18.z);
s.slotFall = fw_asfloat(g.r18.w);
s.slotTf = fw_asfloat(g.r19.x);
s.slotRadiusMin = fw_asfloat(g.r19.y);
s.slotRadiusMax = fw_asfloat(g.r19.z);
s.slotTwinkle = fw_asfloat(g.r19.w);
s.slotUseParent = fw_asfloat(g.r20.x);
s.slotColor = float3(fw_asfloat(g.r20.y), fw_asfloat(g.r20.z), fw_asfloat(g.r20.w));
s.slotColorEnd = float3(fw_asfloat(g.r21.x), fw_asfloat(g.r21.y), fw_asfloat(g.r21.z));
s.killAt = fw_asfloat(g.r21.w);
s.hotHalo = fw_asfloat(g.r22.x);
s.haloTint = fw_asfloat(g.r22.y);
s.styleFrom = fw_asfloat(g.r22.z);
s.styleTo = fw_asfloat(g.r22.w);
s.haloGainEnd = fw_asfloat(g.r23.x);
s.coreWhiteEnd = fw_asfloat(g.r23.y);
s.ringGainEnd = fw_asfloat(g.r23.z);
s.reliteAt = fw_asfloat(g.r23.w);
s.reliteGain = fw_asfloat(g.r24.x);
s.reliteWidth = fw_asfloat(g.r24.y);
s.ribbonShrinkFrom = fw_asfloat(g.r24.z);
s.ribbonShrinkTo = fw_asfloat(g.r24.w);
s.flakeAmp = fw_asfloat(g.r25.x);
s.flakeSpin = fw_asfloat(g.r25.y);
s.slotFlakeAmp = fw_asfloat(g.r25.z);
s.slotColorFromStar = fw_asfloat(g.r25.w);
s.slotWindowPow = fw_asfloat(g.r26.x);
s.slotBirthJitter = fw_asfloat(g.r26.y);
s.slotRingRadius = fw_asfloat(g.r26.z);
s.slotRingWidth = fw_asfloat(g.r26.w);
return s;
}


FW_FN FwFrame fwUnpackFrame(FwFrameGpu g) {
FwFrame s;
s.now = g.r0.x;
s.dt = g.r0.y;
s.scale = g.r0.z;
s.exposure = g.r0.w;
s.occlusion = g.r1.x;
s.headroom = g.r1.y;
s.reserved6 = g.r1.z;
return s;
}




FW_FN float fwClamp01(float x) {
return min(1.0f, max(0.0f, x));
}

FW_FN float fwMix(float a, float b, float t) {
return a + (b - a) * t;
}
FW_FN float2 fwMix2(float2 a, float2 b, float t) {
return a * (1.0f - t) + b * t;
}
FW_FN float3 fwMix3(float3 a, float3 b, float t) {
return a * (1.0f - t) + b * t;
}

FW_FN float fwSmoothstep(float e0, float e1, float x) {
if (e1 <= e0) {
return x < e0 ? 0.0f : 1.0f;
}
float t = fwClamp01((x - e0) / (e1 - e0));
return t * t * (3.0f - 2.0f * t);
}
FW_FN float2 fwNormalizeOr(float2 a, float2 fallback) {
float l = length(a);
return l > 1e-6f ? a * (1.0f / l) : fallback;
}
FW_FN float fwMaxc(float3 c) {
return max(c.r, max(c.g, c.b));
}
FW_FN float3 fwGray(float v) {
return float3(v, v, v);
}


FW_FN float fwSrgbToLinear(float c) {
return c <= 0.04045f ? c / 12.92f : fw_pow((c + 0.055f) / 1.055f, 2.4f);
}
FW_FN float fwLinearToSrgb(float c) {
float x = fwClamp01(c);
return x <= 0.0031308f ? x * 12.92f : 1.055f * fw_pow(x, 1.0f / 2.4f) - 0.055f;
}


FW_FN float fwLinearToSrgbExt(float c) {
float x = max(0.0f, c);
return x <= 0.0031308f ? x * 12.92f : 1.055f * fw_pow(x, 1.0f / 2.4f) - 0.055f;
}

FW_FN float3 fwUnpackColor(uint rgb) {
return float3(fwSrgbToLinear(float((rgb >> 16u) & 255u) / 255.0f),
fwSrgbToLinear(float((rgb >> 8u) & 255u) / 255.0f),
fwSrgbToLinear(float(rgb & 255u) / 255.0f));
}


FW_FN uint fwHash(uint v) {
uint x = v;
x ^= x >> 16u;
x *= 0x7feb352du;
x ^= x >> 15u;
x *= 0x846ca68bu;
x ^= x >> 16u;
return x;
}

FW_FN float fwHash01(uint seed, uint channel) {
return float(fwHash(seed ^ fwHash(channel + 0x9e3779b9u)) >> 8u) * (1.0f / 16777216.0f);
}

FW_FN float fwValueNoise(float x, uint seed) {
float i = floor(x);
float f = x - i;
float u = f * f * (3.0f - 2.0f * f);
uint n = uint(int(i));
return fwMix(fwHash01(seed, n * 2u + 17u), fwHash01(seed, n * 2u + 19u), u);
}




FW_FN float fwRadialDistance(float v0, float k, float t) {
return log(1.0f + k * v0 * t) / k;
}
FW_FN float fwRadialSpeed(float v0, float k, float t) {
return v0 / (1.0f + k * v0 * t);
}

FW_FN float2 fwLinearPart(float2 u0, float2 vterm, float tf, float t) {
return vterm * t + (u0 - vterm) * (tf * (1.0f - exp(-t / tf)));
}
FW_FN float2 fwLinearVelocity(float2 u0, float2 vterm, float tf, float t) {
return vterm + (u0 - vterm) * exp(-t / tf);
}

FW_FN float fwRocketEase(FwStar s, float tau) {
float x = fwClamp01(tau / s.life);
return 1.0f - fw_pow(1.0f - x, s.v0);
}
FW_FN float2 fwRocketPosition(FwStar s, float tau) {
float e = fwRocketEase(s, tau);
return s.o + s.d * (2.0f * (1.0f - e) * e) + s.u0 * (e * e);
}
FW_FN float2 fwRocketVelocity(FwStar s, float tau) {
float x = fwClamp01(tau / s.life);
if (x >= 1.0f) {
return float2(0.0f, 0.0f);
}
float e = 1.0f - fw_pow(1.0f - x, s.v0);
float de = s.v0 / s.life * fw_pow(1.0f - x, s.v0 - 1.0f);
return (s.d * (2.0f - 4.0f * e) + s.u0 * (2.0f * e)) * de;
}

FW_FN float2 fwStarPosition(FwStar s, int m, float tau) {
if (FWM_motion(m) == FW_MOTION_ROCKET) {
return fwRocketPosition(s, tau);
}
return s.o + s.d * fwRadialDistance(s.v0, s.k, tau) + fwLinearPart(s.u0, s.vterm, s.tf, tau);
}
FW_FN float2 fwStarVelocity(FwStar s, int m, float tau) {
if (FWM_motion(m) == FW_MOTION_ROCKET) {
return fwRocketVelocity(s, tau);
}
return s.d * fwRadialSpeed(s.v0, s.k, tau) + fwLinearVelocity(s.u0, s.vterm, s.tf, tau);
}




FW_FN FwStar fwContinueMotion(FwStar parent, int pm, float t, FwStar child) {
FwStar c = child;
c.t0 = parent.t0 + t;
c.o = fwStarPosition(parent, pm, t);
if (FWM_motion(pm) == FW_MOTION_ROCKET) {
c.d = float2(0.0f, 0.0f);
c.v0 = 0.0f;
c.k = parent.k > 0.0f ? parent.k : 0.01f;
c.u0 = fwRocketVelocity(parent, t);
} else {
c.d = parent.d;
c.k = parent.k;
c.v0 = fwRadialSpeed(parent.v0, parent.k, t);
c.u0 = fwLinearVelocity(parent.u0, parent.vterm, parent.tf, t);
}
c.vterm = parent.vterm;
c.tf = parent.tf;
return c;
}




FW_FN float fwPulseIntegral(float x, float rise, float hold, float decay) {
if (x <= 0.0f) {
return 0.0f;
}
float area = 0.0f;
if (rise > 0.0f) {
float a = min(x, rise);
area += a * a / (2.0f * rise);
if (x <= rise) {
return area;
}
}
float h = min(x - rise, hold);
area += h;
if (x <= rise + hold) {
return area;
}
return area + decay * (1.0f - exp(-(x - rise - hold) / decay));
}


FW_FN float fwPulseBox(float x, float dt, float rise, float hold, float decay) {
return (fwPulseIntegral(x, rise, hold, decay) - fwPulseIntegral(x - dt, rise, hold, decay)) / dt;
}
FW_FN float fwPulseSpan(float rise, float hold, float decay) {
return rise + hold + 7.0f * decay;
}


FW_FN float fwSquareCumulative(float x, float duty) {
float fl = floor(x);
return fl * duty + min(x - fl, duty);
}
FW_FN float fwSquareBox(float x, float w, float duty) {
return (fwSquareCumulative(x, duty) - fwSquareCumulative(x - w, duty)) / w;
}




FW_FN float fwKillFadeTime() {
return 0.35f;
}
FW_FN float fwKillFade(FwStar s, int m, float now) {
if (s.t0 >= FWM_killAt(m)) {
return 0.0f;
}
return 1.0f - fwSmoothstep(FWM_killAt(m), FWM_killAt(m) + fwKillFadeTime(), now);
}




FW_FN float fwBurnEnvelope(FwStar s, int m, float tau) {
if (tau < 0.0f || tau > s.life) {
return 0.0f;
}
float u = tau / s.life;
float b = fwSmoothstep(0.0f, FWM_fadeIn(m), tau);
b *= 1.0f + (FWM_igniteGain(m) - 1.0f) * exp(-tau / FWM_igniteTime(m));
b *= 1.0f + (FWM_sustainEnd(m) - 1.0f) * u;
if (FWM_reliteGain(m) != 0.0f) {
float tr = FWM_reliteAt(m) * s.life;
float w = max(FWM_reliteWidth(m), 1e-3f);
b *= max(0.0f, 1.0f + FWM_reliteGain(m) * fwSmoothstep(tr - w, tr, tau) *
(1.0f - fwSmoothstep(tr + w, tr + 3.0f * w, tau)));
}
float f = fwClamp01((u - FWM_fadeFrom(m)) / max(1.0f - FWM_fadeFrom(m), 1e-3f));
b *= fw_pow(1.0f - f, FWM_fadePow(m));
return b * s.gain;
}
FW_FN float fwStarEnvelope(FwStar s, int m, float tau, float dt) {
if (FWM_pulseDecay(m) > 0.0f) {
return tau < 0.0f ? 0.0f : fwPulseBox(tau, dt, FWM_pulseRise(m), FWM_pulseHold(m), FWM_pulseDecay(m)) * s.gain;
}
return fwBurnEnvelope(s, m, tau);
}



FW_FN float fwStarModulation(FwStar s, int m, float tau, float dt) {
float x = 1.0f;
if (FWM_flickerDepth(m) > 0.0f) {
x *= 1.0f + FWM_flickerDepth(m) * (2.0f * fwValueNoise(FWM_flickerHz(m) * tau, s.seed) - 1.0f);
}
if (FWM_twinkleDepth(m) > 0.0f) {
float hz = fwMix(FWM_twinkleHzMin(m), FWM_twinkleHzMax(m), fwHash01(s.seed, 1u));
float w = fw_pow(0.5f + 0.5f * sin(6.2831853f * (hz * tau + fwHash01(s.seed, 2u))), 6.0f);
x *= 1.0f + FWM_twinkleDepth(m) * (w * 4.433f - 1.0f);
}
if (FWM_strobeDepth(m) > 0.0f) {
float on = fwSmoothstep(FWM_strobeFrom(m) * s.life, FWM_strobeFrom(m) * s.life + 0.05f, tau);
float hz = FWM_strobeHz(m) * (0.85f + 0.3f * fwHash01(s.seed, 3u));
float sq = fwSquareBox(hz * tau + fwHash01(s.seed, 4u), hz * dt, FWM_strobeDuty(m));
x *= 1.0f + on * FWM_strobeDepth(m) * (sq / FWM_strobeDuty(m) - 1.0f);
}
return max(x, 0.0f);
}





FW_FN float3 fwStarBodyColor(FwStar s, int m, float tau) {
float u = tau / s.life;
float3 c = fwUnpackColor(s.colMain);
if (FWM_altAt(m) < 1.5f) {
float tc = FWM_altAt(m) * s.life + dot(s.d, FWM_altStagger(m)) +
FWM_altJitter(m) * (2.0f * fwHash01(s.seed, 5u) - 1.0f);
float w = max(FWM_altWidth(m), 1e-3f);
c = fwMix3(c, fwUnpackColor(s.colAlt), fwSmoothstep(tc - 0.5f * w, tc + 0.5f * w, tau));
}
return fwMix3(c, fwUnpackColor(s.colEmber), fwSmoothstep(FWM_emberFrom(m), 1.0f, u));
}

FW_FN float fwHotWeight(int m, float tau) {
return exp(-max(tau, 0.0f) / FWM_hotTime(m));
}
FW_FN float3 fwStarColor(FwStar s, int m, float tau) {
return fwMix3(fwStarBodyColor(s, m, tau), FWM_hot(m), fwHotWeight(m, tau));
}




FW_FN float3 fwHotHaloColor(FwStar s, int m, float tau) {
return fwMix3(fwStarBodyColor(s, m, tau), FWM_hot(m), fwHotWeight(m, tau) * FWM_hotHalo(m));
}
FW_FN float3 fwTintHalo(FwStar s, int m, float3 h) {
float3 e = fwUnpackColor(s.colEmber);
return fwMix3(h, e * (fwMaxc(h) / max(fwMaxc(e), 1e-4f)), FWM_haloTint(m));
}

FW_FN float fwStarSize(FwStar s, int m, float tau) {
float st = FWM_sizeTime(m) > 0.0f ? FWM_sizeTime(m) : s.life;
float r = s.size * (1.0f + (FWM_sizeEnd(m) - 1.0f) * fwSmoothstep(0.0f, st, tau));
if (FWM_swell(m) > 0.0f) {
float x = fwClamp01(tau / s.life);
r *= 1.0f + FWM_swell(m) * fw_pow(x, 1.5f) * (1.0f - x) / 0.18590f;
}
return r;
}





struct FwPrim {
bool drawn FW_DEFAULT(false);
float2 a FW_DEFAULT(float2(0.0f, 0.0f));
float2 b FW_DEFAULT(float2(0.0f, 0.0f));
float ra FW_DEFAULT(1.0f);
float rb FW_DEFAULT(1.0f);
float3 coreA FW_DEFAULT(float3(0.0f, 0.0f, 0.0f));
float3 coreB FW_DEFAULT(float3(0.0f, 0.0f, 0.0f));
float3 haloA FW_DEFAULT(float3(0.0f, 0.0f, 0.0f));
float3 haloB FW_DEFAULT(float3(0.0f, 0.0f, 0.0f));
float haloGain FW_DEFAULT(0.25f);
float haloScale FW_DEFAULT(4.0f);
float ringGain FW_DEFAULT(0.0f);
float ringRadius FW_DEFAULT(2.2f);
float ringWidth FW_DEFAULT(0.6f);
float reachK FW_DEFAULT(10.0f);
int capA FW_DEFAULT(1);
int capB FW_DEFAULT(1);
float2 na FW_DEFAULT(float2(0.0f, 0.0f));
float2 nb FW_DEFAULT(float2(0.0f, 0.0f));


float flakeAmp FW_DEFAULT(0.0f);
float2 flakeK2 FW_DEFAULT(float2(0.0f, 0.0f));
float2 flakeK3 FW_DEFAULT(float2(0.0f, 0.0f));
float2 flakeK5 FW_DEFAULT(float2(0.0f, 0.0f));
};

FW_FN FwPrim fwPrimNone() {
FwPrim q;
q.drawn = false;
q.a = float2(0.0f, 0.0f);
q.b = float2(0.0f, 0.0f);
q.ra = 1.0f;
q.rb = 1.0f;
q.coreA = float3(0.0f, 0.0f, 0.0f);
q.coreB = float3(0.0f, 0.0f, 0.0f);
q.haloA = float3(0.0f, 0.0f, 0.0f);
q.haloB = float3(0.0f, 0.0f, 0.0f);
q.haloGain = 0.25f;
q.haloScale = 4.0f;
q.ringGain = 0.0f;
q.ringRadius = 2.2f;
q.ringWidth = 0.6f;
q.reachK = 10.0f;
q.capA = 1;
q.capB = 1;
q.na = float2(0.0f, 0.0f);
q.nb = float2(0.0f, 0.0f);
q.flakeAmp = 0.0f;
q.flakeK2 = float2(0.0f, 0.0f);
q.flakeK3 = float2(0.0f, 0.0f);
q.flakeK5 = float2(0.0f, 0.0f);
return q;
}





FW_FN FwPrim fwFlake(FwPrim q, float amp, float spin, uint key, uint ch, float t) {
FwPrim o = q;
float rot = 6.2831853f * fwHash01(key, ch) + spin * (2.0f * fwHash01(key, ch + 1u) - 1.0f) * t;
float tumble = spin * (0.6f + 0.8f * fwHash01(key, ch + 2u)) * t + 6.2831853f * fwHash01(key, ch + 3u);
float face = 0.5f + 0.5f * cos(2.0f * tumble);
float a3 = 3.0f * rot + 6.2831853f * fwHash01(key, ch + 4u);
float a5 = 5.0f * rot + 6.2831853f * fwHash01(key, ch + 5u);
o.flakeAmp = amp;
o.flakeK2 = float2(cos(2.0f * rot), sin(2.0f * rot)) * (0.12f + 0.43f * (1.0f - face));
o.flakeK3 = float2(cos(a3), sin(a3)) * (0.1f + 0.25f * fwHash01(key, ch + 6u));
o.flakeK5 = float2(cos(a5), sin(a5)) * (0.06f + 0.16f * fwHash01(key, ch + 7u));
float glint = fwMix(1.0f, 0.3f + 1.87f * face * face, amp);
o.coreA = q.coreA * glint;
o.coreB = q.coreB * glint;
o.haloA = q.haloA * glint;
o.haloB = q.haloB * glint;
o.reachK = max(q.reachK, 1.6f * (1.0f + 1.05f * amp));
return o;
}

FW_FN float fwReachFor(float haloGain, float haloScale, float ringGain, float ringRadius,
float ringWidth) {
float k = 2.6f;
if (haloGain > 0.0f) {
k = max(k, 2.4f * haloScale);
}
if (ringGain > 0.0f) {
k = max(k, ringRadius + 2.6f * ringWidth);
}
return k;
}



FW_FN float2 fwClampRadius(float r, float minR, float power) {
if (r >= minR) {
return float2(r, 1.0f);
}
return float2(minR, fw_pow(max(r, 0.0f) / minR, power));
}


FW_FN FwPrim fwShadeHead(FwStar s, int m, FwFrame f) {
FwPrim q = fwPrimNone();
float tau = f.now - s.t0;
if (tau < 0.0f || tau > s.life || FWM_headGain(m) <= 0.0f) {
return q;
}
float b = fwStarEnvelope(s, m, tau, f.dt) * fwStarModulation(s, m, tau, f.dt) * FWM_headGain(m) *
fwKillFade(s, m, f.now);
if (FWM_darkBeat(m) > 0.0f) {
b *= 1.0f - fwSmoothstep(s.life - FWM_darkBeat(m) - 0.015f, s.life - FWM_darkBeat(m), tau);
}
if (b <= 0.0f) {
return q;
}
float2 p = fwStarPosition(s, m, tau);
float2 v = fwStarVelocity(s, m, tau);
float2 rc = fwClampRadius(fwStarSize(s, m, tau), 1.0f / f.scale, 2.0f);
float r = rc.x;
b *= rc.y;
float len = length(v) * FWM_shutter(m);
float norm = (2.0f * r) / (2.0f * r + len);
float3 c = fwStarColor(s, m, tau) * (b * norm);


float haloGain = FWM_haloGain(m);
float coreWhite = FWM_coreWhite(m);
float ringGain = FWM_ringGain(m);
if (FWM_haloGainEnd(m) >= 0.0f || FWM_coreWhiteEnd(m) >= 0.0f || FWM_ringGainEnd(m) >= 0.0f) {
float w = fwSmoothstep(FWM_styleFrom(m) * s.life, FWM_styleTo(m) * s.life, tau);
if (FWM_haloGainEnd(m) >= 0.0f) {
haloGain = fwMix(FWM_haloGain(m), FWM_haloGainEnd(m), w);
}
if (FWM_coreWhiteEnd(m) >= 0.0f) {
coreWhite = fwMix(FWM_coreWhite(m), FWM_coreWhiteEnd(m), w);
}
if (FWM_ringGainEnd(m) >= 0.0f) {
ringGain = fwMix(FWM_ringGain(m), FWM_ringGainEnd(m), w);
}
}
float3 h = c;
if (FWM_hotHalo(m) != 1.0f) {
h = fwHotHaloColor(s, m, tau) * (b * norm);
}
if (FWM_haloTint(m) > 0.0f) {
h = fwTintHalo(s, m, h);
}
q.drawn = true;
q.a = p - v * FWM_shutter(m);
q.b = p;
q.ra = r;
q.rb = r;
q.coreA = fwMix3(c, fwGray(fwMaxc(c)), coreWhite);
q.coreB = q.coreA;
q.haloA = h;
q.haloB = h;
q.haloGain = haloGain;
q.haloScale = FWM_haloScale(m);
q.ringGain = ringGain;
q.ringRadius = FWM_ringRadius(m);
q.ringWidth = FWM_ringWidth(m);
q.reachK = fwReachFor(haloGain, FWM_haloScale(m), ringGain, FWM_ringRadius(m), FWM_ringWidth(m));
q.capA = 1;
q.capB = 1;
if (FWM_flakeAmp(m) > 0.0f) {
q = fwFlake(q, FWM_flakeAmp(m), FWM_flakeSpin(m), s.seed, 6u, tau);
}
return q;
}





struct FwRibbonSample {
float2 p;
float r;
float3 core;
float3 halo;
};
FW_FN float fwRibbonSpan(FwStar s, int m, float tau) {
if (FWM_ribbonShrinkTo(m) > 0.0f) {
return FWM_ribbonTau(m) *
(1.0f - fwSmoothstep(FWM_ribbonShrinkFrom(m) * s.life, FWM_ribbonShrinkTo(m) * s.life, tau));
}
return FWM_ribbonTau(m);
}
FW_FN float2 fwRibbonWindow(FwStar s, int m, float tau) {
return float2(min(tau, s.life), max(tau - fwRibbonSpan(s, m, tau), 0.0f));
}
FW_FN float2 fwRibbonPoint(FwStar s, int m, float tau, float ts) {
float age = tau - ts;
float2 p = fwStarPosition(s, m, ts);
p.y += 0.5f * FWM_ribbonSag(m) * age * age;
return p;
}
FW_FN FwRibbonSample fwRibbonSample(FwStar s, int m, FwFrame f, float tau, float ts) {


float x = fwClamp01((tau - ts) / FWM_ribbonTau(m));
if (FWM_ribbonShrinkTo(m) > 0.0f) {
x = fwClamp01((tau - ts) / max(fwRibbonSpan(s, m, tau), 1e-4f));
}
float taper = fw_pow(1.0f - x, FWM_ribbonTaperTail(m));
if (FWM_ribbonTaperHead(m) > 0.0f) {
taper *= fwSmoothstep(0.0f, FWM_ribbonTaperHead(m), x);
}
float b = fwBurnEnvelope(s, m, ts) * FWM_ribbonGain(m) * taper * fwKillFade(s, m, f.now);
float3 e = fwUnpackColor(s.colEmber);
float ew = FWM_ribbonEmber(m) * fwSmoothstep(0.2f, 1.0f, x);
float3 c = fwMix3(fwStarColor(s, m, ts), FWM_trail(m), FWM_ribbonColorMix(m));
c = fwMix3(c, e, ew);
float2 rc = fwClampRadius(fwStarSize(s, m, ts) * FWM_ribbonWidth(m) * taper, 1.0f / f.scale, 1.0f);
b *= rc.y;
c = c * b;
float3 h = c;
if (FWM_hotHalo(m) != 1.0f) {
h = fwMix3(fwMix3(fwHotHaloColor(s, m, ts), FWM_trail(m), FWM_ribbonColorMix(m)), e, ew) * b;
}
if (FWM_haloTint(m) > 0.0f) {
h = fwTintHalo(s, m, h);
}
FwRibbonSample o;
o.p = fwRibbonPoint(s, m, tau, ts);
o.r = rc.x;
o.core = fwMix3(c, fwGray(fwMaxc(c)), FWM_ribbonCoreWhite(m));
o.halo = h;
return o;
}




FW_FN FwPrim fwShadeRibbon(FwStar s, int m, FwFrame f, int i) {
FwPrim q = fwPrimNone();
int n = FWM_ribbonPieces(m);
if (n <= 0 || i < 0 || i >= n) {
return q;
}
float tau = f.now - s.t0;
if (tau < 0.0f) {
return q;
}
float2 win = fwRibbonWindow(s, m, tau);
float tNew = win.x;
float tOld = win.y;
if (!(tNew > tOld + 1e-4f)) {
return q;
}
float stepT = (tNew - tOld) / float(n);
FwRibbonSample sa = fwRibbonSample(s, m, f, tau, tNew - float(i + 1) * stepT);
FwRibbonSample sb = fwRibbonSample(s, m, f, tau, tNew - float(i) * stepT);
if (fwMaxc(sa.halo) <= 0.0f && fwMaxc(sb.halo) <= 0.0f) {
return q;
}
float2 ab = sb.p - sa.p;
if (dot(ab, ab) < 1e-8f) {
return q;
}
float2 u = fwNormalizeOr(ab, float2(0.0f, -1.0f));
q.na = u;
q.nb = u;
if (i + 1 < n) {
float2 uo = fwNormalizeOr(sa.p - fwRibbonPoint(s, m, tau, tNew - float(i + 2) * stepT), u);
q.na = fwNormalizeOr(uo + u, u);
}
if (i > 0) {
float2 un = fwNormalizeOr(fwRibbonPoint(s, m, tau, tNew - float(i - 1) * stepT) - sb.p, u);
q.nb = fwNormalizeOr(u + un, u);
}
q.drawn = true;
q.a = sa.p;
q.b = sb.p;
q.ra = sa.r;
q.rb = sb.r;
q.coreA = sa.core;
q.coreB = sb.core;
q.haloA = sa.halo;
q.haloB = sb.halo;
q.haloGain = FWM_ribbonHaloGain(m);
q.haloScale = FWM_ribbonHaloScale(m);
q.ringGain = 0.0f;
q.reachK = fwReachFor(FWM_ribbonHaloGain(m), FWM_ribbonHaloScale(m), 0.0f, 0.0f, 0.0f);


q.capA = i == n - 1 ? 1 : 0;
q.capB = i == 0 ? 1 : 0;
return q;
}


struct FwSlotBirth {
bool ok;
float tb;
uint key;
};
FW_FN FwSlotBirth fwSlotBirth(FwStar s, int m, int j, float tau) {
FwSlotBirth r;
r.ok = false;
r.tb = 0.0f;
r.key = 0u;
if (FWM_slotMode(m) == FW_SLOTS_STREAM) {
float tA = FWM_slotFrom(m) * s.life;
float tB = FWM_slotTo(m) * s.life;
float tc = min(tau, tB);
if (tc < tA) {
return r;
}
int latest = int(floor((tc - tA) * FWM_slotRate(m)));


int idx = latest - (latest + FWM_slots(m) - j) % FWM_slots(m);
if (idx < 0) {
return r;
}
r.ok = true;
r.key = fwHash(s.seed + 0x632be5abu * uint(idx + 1));
r.tb = tA + float(idx) / FWM_slotRate(m);
if (FWM_slotBirthJitter(m) > 0.0f) {


r.tb = tA + (float(idx) + FWM_slotBirthJitter(m) * fwHash01(r.key, 9u)) / FWM_slotRate(m);
}
return r;
}
if (FWM_slotMode(m) == FW_SLOTS_POPS) {
r.ok = true;
r.key = fwHash(s.seed + 0x85ebca77u * uint(j + 1));
float u = fwHash01(r.key, 1u);
if (FWM_slotWindowPow(m) != 1.0f) {
u = fw_pow(u, FWM_slotWindowPow(m));
}
r.tb = FWM_slotFrom(m) * s.life + FWM_slotWindow(m) * u;
}
return r;
}

FW_FN float fwSlotSpan(int m) {
return FWM_slotDelay(m) + FWM_slotDelayJitter(m) + fwPulseSpan(FWM_slotRise(m), FWM_slotHold(m), FWM_slotDecay(m));
}



FW_FN FwPrim fwShadeSlot(FwStar s, int m, FwFrame f, int j) {
FwPrim q = fwPrimNone();
if (FWM_slotMode(m) == FW_SLOTS_NONE || j < 0 || j >= FWM_slots(m)) {
return q;
}
float tau = f.now - s.t0;
if (tau < 0.0f) {
return q;
}
FwSlotBirth birth = fwSlotBirth(s, m, j, tau);
if (!birth.ok) {
return q;
}
float tb = birth.tb;
uint key = birth.key;
float age = tau - tb;
float delay = FWM_slotDelay(m) + FWM_slotDelayJitter(m) * fwHash01(key, 2u);
float span = delay + fwPulseSpan(FWM_slotRise(m), FWM_slotHold(m), FWM_slotDecay(m));
if (age < 0.0f || age > span) {
return q;
}
float b = fwPulseBox(age - delay, f.dt, FWM_slotRise(m), FWM_slotHold(m), FWM_slotDecay(m)) * FWM_slotGain(m) *
fwKillFade(s, m, f.now);
if (FWM_slotMode(m) == FW_SLOTS_STREAM) {
b *= fwMix(s.gain, fwBurnEnvelope(s, m, tb), FWM_slotUseParent(m));
} else {
b *= s.gain;
}
if (FWM_slotTwinkle(m) > 0.0f) {
float hz = 4.0f + 5.0f * fwHash01(key, 3u);
float w = fw_pow(0.5f + 0.5f * sin(6.2831853f * (hz * age + fwHash01(key, 4u))), 6.0f);
b *= 1.0f + FWM_slotTwinkle(m) * (w * 4.433f - 1.0f);
}
if (b <= 0.0f) {
return q;
}
float ang = 6.2831853f * fwHash01(key, 5u);
float2 dir = float2(cos(ang), sin(ang));
float2 pb = fwStarPosition(s, m, tb);
float2 u0 = fwStarVelocity(s, m, tb) * FWM_slotInherit(m) +
dir * (FWM_slotSpeed(m) * (0.35f + 0.65f * fwHash01(key, 6u)));
float2 vterm = float2(s.vterm.x, FWM_slotFall(m));
float2 off = dir * fwMix(FWM_slotRadiusMin(m), FWM_slotRadiusMax(m), fwHash01(key, 7u));
float2 p = pb + off + fwLinearPart(u0, vterm, FWM_slotTf(m), age);
float2 v = fwLinearVelocity(u0, vterm, FWM_slotTf(m), age);
float2 rc = fwClampRadius(
FWM_slotSize(m) * (0.7f + 0.6f * fwHash01(key, 8u)) * (1.0f - 0.35f * fwClamp01(age / span)),
1.0f / f.scale, 2.0f);
float r = rc.x;
b *= rc.y;
float len = length(v) * FWM_shutter(m);
float3 c0 = FWM_slotColor(m);
if (FWM_slotColorFromStar(m) > 0.0f) {
c0 = fwMix3(FWM_slotColor(m), fwUnpackColor(s.colAlt), FWM_slotColorFromStar(m));
}
float3 c = fwMix3(c0, FWM_slotColorEnd(m), fwClamp01(age / span)) *
(b * (2.0f * r) / (2.0f * r + len));
q.drawn = true;
q.a = p - v * FWM_shutter(m);
q.b = p;
q.ra = r;
q.rb = r;
q.coreA = fwMix3(c, fwGray(fwMaxc(c)), FWM_slotCoreWhite(m));
q.coreB = q.coreA;
q.haloA = c;
q.haloB = c;
q.haloGain = FWM_slotHaloGain(m);
q.haloScale = FWM_slotHaloScale(m);
q.ringGain = FWM_slotRingGain(m);
q.ringRadius = FWM_slotRingRadius(m);
q.ringWidth = FWM_slotRingWidth(m);
q.reachK = fwReachFor(FWM_slotHaloGain(m), FWM_slotHaloScale(m), FWM_slotRingGain(m), FWM_slotRingRadius(m), FWM_slotRingWidth(m));
q.capA = 1;
q.capB = 1;
if (FWM_slotFlakeAmp(m) > 0.0f) {
q = fwFlake(q, FWM_slotFlakeAmp(m), FWM_flakeSpin(m), key, 10u, age);
}
return q;
}


FW_FN int fwStarMaterialIndex(FwStar s) {
return int(s.mat & FW_STAR_MAT_MASK);
}
FW_FN bool fwStarHasSlots(FwStar s, int m) {
return FWM_slotMode(m) != FW_SLOTS_NONE && (s.mat & FW_STAR_NO_SLOTS) == 0u;
}



FW_FN int fwPartCount(int m) {
return 1 + FWM_ribbonPieces(m) + (FWM_slotMode(m) != FW_SLOTS_NONE ? FWM_slots(m) : 0);
}
FW_FN int fwStarPartCount(FwStar s, int m) {
return 1 + FWM_ribbonPieces(m) + (fwStarHasSlots(s, m) ? FWM_slots(m) : 0);
}
FW_FN FwPrim fwShadePart(FwStar s, int m, FwFrame f, int part) {
if (part == 0) {
return fwShadeHead(s, m, f);
}
int k = part - 1;
if (k < FWM_ribbonPieces(m)) {
return fwShadeRibbon(s, m, f, k);
}
if ((s.mat & FW_STAR_NO_SLOTS) != 0u) {
return fwPrimNone();
}
return fwShadeSlot(s, m, f, k - FWM_ribbonPieces(m));
}







FW_FN float2 fwQuadCorner(FwPrim q, int corner) {
float2 ab = q.b - q.a;
float len = length(ab);
float2 u = len > 1e-6f ? ab * (1.0f / len) : float2(1.0f, 0.0f);
float2 n = float2(-u.y, u.x);
float bigR = max(q.ra, q.rb) * q.reachK;
float side = corner == 1 || corner == 3 ? bigR : -bigR;
if (corner < 2) {
float sa = -bigR;
if (q.capA == 0) {
float k = dot(n, q.na) / max(dot(u, q.na), 1e-3f);
sa = min(0.5f * len, max(-bigR, -side * k));
}
return q.a + u * sa + n * side;
}
float sb = bigR;
if (q.capB == 0) {
float k = dot(n, q.nb) / max(dot(u, q.nb), 1e-3f);
sb = min(bigR, max(-0.5f * len, -side * k));
}
return q.b + u * sb + n * side;
}





FW_FN float fwPulseVisibleSpan(FwStar s, int m) {
float3 hc = FWM_hot(m);
float c = max(max(fwMaxc(fwUnpackColor(s.colMain)), fwMaxc(fwUnpackColor(s.colAlt))),
max(fwMaxc(fwUnpackColor(s.colEmber)), fwMaxc(hc)));
float peak = s.gain * FWM_headGain(m) * c * (1.0f + max(FWM_haloGain(m), 0.0f) + max(FWM_ringGain(m), 0.0f)) *
(1.0f + max(FWM_flickerDepth(m), 0.0f)) * (1.0f + 3.433f * max(FWM_twinkleDepth(m), 0.0f)) *
(1.0f + max(FWM_strobeDepth(m), 0.0f) * (1.0f / max(FWM_strobeDuty(m), 0.05f) - 1.0f));
float n = max(1.0f, log(max(peak, 1e-30f) / 3e-4f));
return FWM_pulseRise(m) + FWM_pulseHold(m) + n * FWM_pulseDecay(m);
}






FW_FN float fwStarEnd(FwStar s, int m) {
float end = s.life;
if (FWM_pulseDecay(m) > 0.0f) {
end = min(end, fwPulseVisibleSpan(s, m));
}
if (FWM_ribbonPieces(m) > 0) {
float ribbonEnd = s.life + FWM_ribbonTau(m);
if (FWM_ribbonShrinkTo(m) > 0.0f) {
ribbonEnd = min(ribbonEnd, max(s.life, FWM_ribbonShrinkTo(m) * s.life));
}
end = max(end, ribbonEnd);
}
if (!fwStarHasSlots(s, m)) {
return s.t0 + end;
}
if (FWM_slotMode(m) == FW_SLOTS_STREAM) {
float late = FWM_slotBirthJitter(m) > 0.0f ? FWM_slotBirthJitter(m) / FWM_slotRate(m) : 0.0f;
end = max(end, FWM_slotTo(m) * s.life + late + fwSlotSpan(m));
} else if (FWM_slotMode(m) == FW_SLOTS_POPS) {
end = max(end, FWM_slotFrom(m) * s.life + FWM_slotWindow(m) + fwSlotSpan(m));
}
return s.t0 + end;
}







struct FwLight {
bool lit;
float3 c;
};
FW_FN FwLight fwSpriteLight(FwPrim q, float2 p) {
FwLight o;
o.lit = false;
o.c = float3(0.0f, 0.0f, 0.0f);


if ((q.capA == 0 && dot(p - q.a, q.na) < 0.0f) || (q.capB == 0 && dot(p - q.b, q.nb) >= 0.0f)) {
return o;
}
float2 ab = q.b - q.a;
float len2 = dot(ab, ab);
float t = len2 > 1e-8f ? fwClamp01(dot(p - q.a, ab) / len2) : 0.0f;
float d = length(p - (q.a + ab * t));
float r = q.ra + (q.rb - q.ra) * t;
float reach = r * q.reachK;
if (d >= reach) {
return o;
}
float x = d / r;
float w = d / reach;
w = w * w;
w = 1.0f - w * w;
w *= w;
float hx = x / q.haloScale;
float halo = q.haloGain * exp(-hx * hx);
if (q.ringGain > 0.0f) {
float rx = (x - q.ringRadius) / q.ringWidth;
halo += q.ringGain * exp(-rx * rx);
}
float core = exp(-x * x);
if (q.flakeAmp > 0.0f) {



float2 z = (p - (q.a + ab * t)) * (1.0f / max(d, 1e-6f));
float2 z2 = float2(z.x * z.x - z.y * z.y, 2.0f * z.x * z.y);
float2 z3 = float2(z2.x * z.x - z2.y * z.y, z2.x * z.y + z2.y * z.x);
float2 z5 = float2(z3.x * z2.x - z3.y * z2.y, z3.x * z2.y + z3.y * z2.x);
float shape = dot(q.flakeK2, z2) + dot(q.flakeK3, z3) + dot(q.flakeK5, z5);
float xf = x / max(0.25f, 1.0f + q.flakeAmp * shape);
float xf2 = xf * xf;
core = exp(-xf2 * xf2);
}
o.lit = true;
o.c = (fwMix3(q.coreA, q.coreB, t) * core + fwMix3(q.haloA, q.haloB, t) * halo) * w;
return o;
}




struct FwPixel {
float r FW_DEFAULT(0.0f);
float g FW_DEFAULT(0.0f);
float b FW_DEFAULT(0.0f);
float a FW_DEFAULT(0.0f);
};


FW_FN float fwDitherNoise(uint x, uint y, uint frame) {
uint h = fwHash(x * 73856093u ^ y * 19349663u ^ frame * 83492791u);
return float(h >> 8u) * (1.0f / 16777216.0f) - 0.5f;
}







FW_FN float3 fwToneMap(float3 hdr, float exposure, float headroom) {
float m = fwMaxc(hdr) * exposure;
if (m <= 0.0f) {
return fwGray(0.0f);
}
float hot = fwSmoothstep(1.5f, 6.0f, m);
float peak = (1.0f - exp(-m)) + (headroom - 1.0f) * hot;
float3 c = hdr * (exposure * peak / max(m, 1e-6f));
return fwMix3(c, fwGray(peak), 0.6f * hot);
}




FW_FN float fwCoverAlpha(float m, float k) {
return min(1.0f, m * (k + (1.0f - k) * m * m));
}







FW_FN FwPixel fwResolvePixel(float3 hdr, FwFrame f, float noise) {
FwPixel p;
p.r = 0.0f;
p.g = 0.0f;
p.b = 0.0f;
p.a = 0.0f;
if (fwMaxc(hdr) * f.exposure <= 0.0f) {
return p;
}
float3 c = fwToneMap(hdr, f.exposure, 1.0f);
p.r = fwLinearToSrgb(c.r);
p.g = fwLinearToSrgb(c.g);
p.b = fwLinearToSrgb(c.b);
float top = max(p.r, max(p.g, p.b));

float amp = min(1.0f, top * 255.0f) / 255.0f;
p.r = fwClamp01(p.r + noise * amp);
p.g = fwClamp01(p.g + noise * amp);
p.b = fwClamp01(p.b + noise * amp);
p.a = fwCoverAlpha(max(p.r, max(p.g, p.b)), f.occlusion);
return p;
}





FW_FN float fwMaxHeadroom() {
return 2.5f;
}
FW_FN float fwHdrHeadroom(float display, float cap) {
if (cap <= 0.0f) {
return 1.0f;
}
return max(1.0f, min(display, min(cap, fwMaxHeadroom())));
}


FW_FN float fwHeadroomEase(float h, float target, float dt) {
return target + (h - target) * exp(-max(0.0f, dt) / 0.25f);
}









FW_FN FwPixel fwResolvePixelHdr(float3 hdr, FwFrame f) {
FwPixel p;
p.r = 0.0f;
p.g = 0.0f;
p.b = 0.0f;
p.a = 0.0f;
if (fwMaxc(hdr) * f.exposure <= 0.0f) {
return p;
}
float3 c = fwToneMap(hdr, f.exposure, max(1.0f, f.headroom));
p.r = c.r;
p.g = c.g;
p.b = c.b;
p.a = fwCoverAlpha(fwLinearToSrgb(fwMaxc(c)), f.occlusion);
return p;
}




FW_FN float3 fwOverWhite(float3 hdr, float exposure, float headroom) {
if (fwMaxc(hdr) * exposure <= 1.5f) {
return fwGray(0.0f);
}
float3 hi = fwToneMap(hdr, exposure, max(1.0f, headroom));
float3 lo = fwToneMap(hdr, exposure, 1.0f);
return float3(max(0.0f, hi.r - lo.r), max(0.0f, hi.g - lo.g), max(0.0f, hi.b - lo.b));
}





FW_FN FwPixel fwResolvePixelOverWhite(float3 hdr, FwFrame f) {
float3 e = fwOverWhite(hdr, f.exposure, f.headroom);
FwPixel p;
p.r = e.r;
p.g = e.g;
p.b = e.b;
p.a = 0.0f;
return p;
}




FW_FN float fwSpamHeatDecay(float age) {
return exp(-max(0.0f, age) / 0.8f);
}


FW_FN float fwSpamHeatTap(float heat, float sinceLastTap) {
return min(4.0f, heat * fwSpamHeatDecay(sinceLastTap) + 1.0f);
}


FW_FN float fwSpamLevel(float heat) {
return fwClamp01((heat - 1.5f) / 2.5f);
}

#endif
@msgr_quicksnap_fireworks_shade_vert.glsl






uniform vec4 uFrame0;
uniform vec4 uFrame1;
layout(location = 0) in uint aRef;

out vec4 vAxis;
out vec4 vRadii;
out vec4 vCoreA;
out vec4 vCoreB;
out vec4 vHaloA;
out vec4 vHaloB;
out vec4 vRing;
out vec4 vCuts;
out vec4 vFlake0;
out vec4 vFlake1;

void main() {
FwFrameGpu fg;
fg.r0 = uFrame0;
fg.r1 = uFrame1;
FwFrame f = fwUnpackFrame(fg);
FwStar s = fwUnpackStar(fwFetchStar(int(aRef >> 7u)));
int m = fwStarMaterialIndex(s);
int part = int(aRef & 127u);
#if defined(FW_SHADE_HEAD)
FwPrim q = fwShadeHead(s, m, f);
#elif defined(FW_SHADE_RIBBON)
FwPrim q = fwShadeRibbon(s, m, f, part - 1);
#elif defined(FW_SHADE_SLOT)

FwPrim q = fwPrimNone();
if ((s.mat & FW_STAR_NO_SLOTS) == 0u) {
q = fwShadeSlot(s, m, f, part - 1 - FWM_ribbonPieces(m));
}
#else
FwPrim q = fwShadePart(s, m, f, part);
#endif
vAxis = vec4(q.a, q.b);
vRadii = vec4(q.ra, q.rb, q.reachK, q.drawn ? 1.0f : 0.0f);
vCoreA = vec4(q.coreA, q.haloGain);
vCoreB = vec4(q.coreB, q.haloScale);
vHaloA = vec4(q.haloA, q.ringGain);
vHaloB = vec4(q.haloB, q.ringRadius);
vRing = vec4(q.ringWidth, float(q.capA), float(q.capB), q.flakeAmp);
vCuts = vec4(q.na, q.nb);
vFlake0 = vec4(q.flakeK2, q.flakeK3);
vFlake1 = vec4(q.flakeK5, 0.0f, 0.0f);
gl_Position = vec4(0.0f, 0.0f, 0.0f, 1.0f);
}
@msgr_quicksnap_fireworks_sprite_frag.glsl


flat in vec2 vA;
flat in vec2 vB;
flat in vec4 vRadii;
flat in vec3 vCoreA;
flat in vec3 vCoreB;
flat in vec3 vHaloA;
flat in vec3 vHaloB;
flat in vec4 vHalo;
flat in vec4 vRing;
flat in vec4 vCuts;
flat in vec4 vFlake0;
flat in vec2 vFlake1;
in vec2 vP;
layout(location = 0) out vec4 oLight;

void main() {
FwPrim q = fwPrimNone();
q.drawn = true;
q.a = vA;
q.b = vB;
q.ra = vRadii.x;
q.rb = vRadii.y;
q.reachK = vRadii.z;
q.coreA = vCoreA;
q.coreB = vCoreB;
q.haloA = vHaloA;
q.haloB = vHaloB;
q.haloGain = vHalo.x;
q.haloScale = vHalo.y;
q.ringGain = vHalo.z;
q.ringRadius = vHalo.w;
q.ringWidth = vRing.x;
q.capA = int(vRing.y);
q.capB = int(vRing.z);
q.flakeAmp = vRing.w;
q.na = vCuts.xy;
q.nb = vCuts.zw;
q.flakeK2 = vFlake0.xy;
q.flakeK3 = vFlake0.zw;
q.flakeK5 = vFlake1;
FwLight l = fwSpriteLight(q, vP);
if (!l.lit) {
discard;
}
oLight = vec4(l.c, 0.0f);
}
@msgr_quicksnap_fireworks_sprite_vert.glsl



uniform float uScale;
uniform vec2 uViewPt;

layout(location = 0) in vec4 aAxis;
layout(location = 1) in vec4 aRadii;
layout(location = 2) in vec4 aCoreA;
layout(location = 3) in vec4 aCoreB;
layout(location = 4) in vec4 aHaloA;
layout(location = 5) in vec4 aHaloB;
layout(location = 6) in vec4 aRing;
layout(location = 7) in vec4 aCuts;
layout(location = 8) in vec4 aFlake0;
layout(location = 9) in vec4 aFlake1;

flat out vec2 vA;
flat out vec2 vB;
flat out vec4 vRadii;
flat out vec3 vCoreA;
flat out vec3 vCoreB;
flat out vec3 vHaloA;
flat out vec3 vHaloB;
flat out vec4 vHalo;
flat out vec4 vRing;
flat out vec4 vCuts;
flat out vec4 vFlake0;
flat out vec2 vFlake1;
out vec2 vP;

void main() {
if (aRadii.w == 0.0f) {
gl_Position = vec4(-2.0f, -2.0f, 0.0f, 1.0f);
return;
}
FwPrim q = fwPrimNone();
q.drawn = true;
q.a = aAxis.xy;
q.b = aAxis.zw;
q.ra = aRadii.x;
q.rb = aRadii.y;
q.reachK = aRadii.z;
q.capA = int(aRing.y);
q.capB = int(aRing.z);
q.na = aCuts.xy;
q.nb = aCuts.zw;

int corner = gl_VertexID & 3;
vec2 p = fwQuadCorner(q, corner);



if (corner < 2 ? q.capA == 0 : q.capB == 0) {
vec2 u = fwNormalizeOr(q.b - q.a, vec2(1.0f, 0.0f));
p += u * ((corner < 2 ? -1.0f : 1.0f) / uScale);
}
vP = p;
vA = q.a;
vB = q.b;
vRadii = vec4(aRadii.xyz, 0.0f);
vCoreA = aCoreA.rgb;
vCoreB = aCoreB.rgb;
vHaloA = aHaloA.rgb;
vHaloB = aHaloB.rgb;
vHalo = vec4(aCoreA.w, aCoreB.w, aHaloA.w, aHaloB.w);
vRing = aRing;
vCuts = aCuts;
vFlake0 = aFlake0;
vFlake1 = aFlake1.xy;
gl_Position = vec4(p / uViewPt * vec2(2.0f, -2.0f) + vec2(-1.0f, 1.0f), 0.0f, 1.0f);
}
