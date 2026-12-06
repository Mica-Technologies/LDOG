package com.limitlessdev.ldog.config;

import com.limitlessdev.ldog.Tags;
import net.minecraftforge.common.config.Config;
import net.minecraftforge.common.config.ConfigManager;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Config(modid = Tags.MODID)
public class LDOGConfig {

    // ---- Global Preset ----

    @Config.Comment({
        "LDOG config preset: custom, vanilla, performance, default, fancy, or ultra.",
        "Picking a preset overwrites all major visual + perf toggles at once.",
        "Font settings, tint colors, FPS limits, and borderless-fullscreen are",
        "preserved across preset changes since they're user-specific."
    })
    public static String globalPreset = "custom";

    // ---- OptiFine Feature Parity (CTM / emissive / dynamic lights / lighting) ----
    // All shipped. Each auto-defers to OptiFine when it is installed, per the
    // per-feature interop modes in the "OptiFine Interop" section below.

    @Config.Comment({
        "Enable connected textures (CTM).",
        "Auto-disabled when OptiFine is detected."
    })
    public static boolean enableConnectedTextures = true;

    @Config.Comment({
        "Enable emissive texture rendering.",
        "Auto-disabled when OptiFine is detected."
    })
    public static boolean enableEmissiveTextures = true;

    @Config.Comment({
        "Enable dynamic lights (light from held items).",
        "Auto-disabled when OptiFine is detected."
    })
    public static boolean enableDynamicLights = true;

    @Config.Comment("Update interval for dynamic lights. 0 = Smooth (every frame, best quality), 1 = every tick, 2+ = every N ticks (better performance).")
    @Config.RangeInt(min = 0, max = 20)
    public static int dynamicLightsUpdateInterval = 1;

    @Config.Comment("Enable lighting customization (color temperature, brightness, night darkness, HDR).")
    public static boolean enableLightTemperature = false;

    @Config.Comment("Block light (torches/lamps) red multiplier.")
    @Config.RangeDouble(min = 0.5, max = 1.5)
    public static double blockLightRed = 1.25;

    @Config.Comment("Block light green multiplier.")
    @Config.RangeDouble(min = 0.5, max = 1.5)
    public static double blockLightGreen = 1.0;

    @Config.Comment("Block light blue multiplier.")
    @Config.RangeDouble(min = 0.5, max = 1.5)
    public static double blockLightBlue = 0.7;

    @Config.Comment("Sky light (sun/moon) red multiplier.")
    @Config.RangeDouble(min = 0.5, max = 1.5)
    public static double skyLightRed = 0.8;

    @Config.Comment("Sky light green multiplier.")
    @Config.RangeDouble(min = 0.5, max = 1.5)
    public static double skyLightGreen = 0.88;

    @Config.Comment("Sky light blue multiplier.")
    @Config.RangeDouble(min = 0.5, max = 1.5)
    public static double skyLightBlue = 1.25;

    @Config.Comment("Overall brightness boost. -1.0 = very dark, 0.0 = vanilla, 1.0 = very bright.")
    @Config.RangeDouble(min = -1.0, max = 1.0)
    public static double lightBrightnessBoost = 0.0;

    @Config.Comment("Night darkness multiplier. 1.0 = vanilla, >1.0 = darker nights, 100.0 = pitch black at night.")
    @Config.RangeDouble(min = 0.5, max = 100.0)
    public static double nightDarkness = 1.0;

    @Config.Comment("Enable pseudo-HDR tonemapping (ACES filmic curve for cinematic contrast).")
    public static boolean enableHDR = true;

    @Config.Comment({
        "Better Grass rendering mode.",
        "off = vanilla, fast = always show grass top on sides, fancy = only when neighbor below is also grass."
    })
    public static String betterGrass = "fancy";

    @Config.Comment("Enable Better Snow (snow-textured sides on blocks with snow layers on top).")
    public static boolean enableBetterSnow = true;

    @Config.Comment("Enable natural textures (random rotation/flip of block textures to reduce visual repetition).")
    public static boolean enableNaturalTextures = true;

    @Config.Comment("Enable custom colors from resource packs (custom grass/foliage colormaps, redstone wire colors, etc.).")
    public static boolean enableCustomColors = true;

    @Config.Comment("Enable random entity textures from resource packs (multiple texture variants per mob type).")
    public static boolean enableRandomEntityTextures = true;

    @Config.Comment("Show performance metrics overlay in the upper-left corner (FPS, frame time, memory, culling stats).")
    public static boolean enablePerformanceOverlay = false;

    // ---- Visual: Anti-aliasing / Texture filtering ----

    @Config.Comment("Enable anisotropic filtering (sharpens textures viewed at glancing angles).")
    public static boolean enableAnisotropicFiltering = false;

    @Config.Comment("Anisotropic filtering level. Clamped to the GPU's reported maximum if higher.")
    @Config.RangeInt(min = 2, max = 16)
    public static int anisotropicLevel = 4;

    @Config.Comment({
        "Extended-border mipmaps: pads each atlas sprite with an edge-extended halo so",
        "anisotropic sampling at grazing angles cannot bleed into neighboring sprites.",
        "Fixes the faint block-edge lines visible at distance when AF is on.",
        "Grows atlas size (~3x for 16x packs) — enable only alongside Anisotropic Filtering.",
        "Changes take effect on next resource reload (auto-triggered on save)."
    })
    public static boolean enableExtendedBorderMipmaps = false;

    // ---- Font Rendering (Phase C3: Smooth Font absorption) ----

    @Config.Comment({
        "Enable LDOG's smooth font rendering (replaces Smooth Font mod functionality).",
        "Auto-disabled when OptiFine is detected."
    })
    public static boolean enableSmoothFont = true;

    @Config.Comment({
        "Use HD ASCII font PNG from resource pack if available.",
        "Checks optifine/font/ascii.png and mcpatcher/font/ascii.png.",
        "Falls back to vanilla textures/font/ascii.png when not present.",
        "Ignored when useTTFFont is on (TTF takes priority)."
    })
    public static boolean useHDFontTexture = true;

    @Config.Comment({
        "Runtime TTF rasterization — rasterize glyphs from a system TrueType",
        "font at startup using Java AWT, similar to Smooth Font's default mode.",
        "Produces pixel-perfect antialiased glyphs at the chosen cell size,",
        "which is crisper than any filter applied to a pre-rasterized atlas.",
        "Overrides useHDFontTexture when enabled (TTF is the active atlas)."
    })
    public static boolean useTTFFont = false;

    @Config.Comment({
        "TTF font family name. Logical names (SansSerif, Serif, Monospaced,",
        "Dialog, DialogInput) are guaranteed resolvable; OS-specific names",
        "(Arial, Segoe UI, etc.) fall back to the system default if missing."
    })
    public static String ttfFontFamily = "SansSerif";

    @Config.Comment("Request a bold face from the TTF font.")
    public static boolean ttfBold = false;

    @Config.Comment("Request an italic face from the TTF font.")
    public static boolean ttfItalic = false;

    @Config.Comment({
        "Enable LCD subpixel rendering for the TTF rasterizer.",
        "Uses Java AWT's TEXT_ANTIALIAS_LCD_HRGB hint instead of plain",
        "grayscale antialiasing — yields visibly sharper glyph edges on",
        "horizontal-RGB-stripe LCDs (most desktop monitors), but causes",
        "colored fringing on rotated displays or atypical subpixel layouts.",
        "Toggle off if you see red/blue tint at glyph edges."
    })
    public static boolean ttfSubpixel = false;

    @Config.Comment({
        "AWT point size for TTF rasterization. Roughly 70-80% of ttfCellSize",
        "gives good results — larger values risk clipping ascenders/descenders,",
        "smaller values leave empty padding inside each cell."
    })
    @Config.RangeInt(min = 8, max = 96)
    public static int ttfFontSize = 24;

    @Config.Comment({
        "Pixel size of each cell in the 16x16 glyph atlas. Full atlas is",
        "16 * ttfCellSize on a side. Larger = sharper base level (mipmaps",
        "handle downsampling for smaller GUI scales). 32 is a good default;",
        "64 looks slightly crisper on 4K displays at the cost of ~4x memory."
    })
    @Config.RangeInt(min = 8, max = 128)
    public static int ttfCellSize = 32;

    @Config.Comment({
        "Font antialiasing level. Applies when an HD font texture is active.",
        "  off       — GL_NEAREST (blocky, vanilla look).",
        "  bilinear  — GL_LINEAR on the base level (smooth at 1:1, but aliased at",
        "              GUI scale because the HD atlas has no mip chain).",
        "  trilinear — GL_LINEAR_MIPMAP_LINEAR with generated mipmaps. Smoothest:",
        "              the GPU picks a pre-downsampled level matching the screen",
        "              footprint and trilinearly blends between levels.",
        "Changes take effect on next resource reload."
    })
    public static String fontAntialiasing = "trilinear";

    @Config.Comment({
        "Mipmap LOD bias for the HD font texture when trilinear AA is on.",
        "Negative values shift sampling toward sharper (higher-detail) levels,",
        "recovering crispness that box-filter mipmap generation loses at heavy",
        "downsampling. Typical range: -1.0 (sharp) to 0.0 (GPU default).",
        "Ignored in off/bilinear modes."
    })
    @Config.RangeDouble(min = -4.0, max = 4.0)
    public static double fontLodBias = -0.5;

    @Config.Comment({
        "Anisotropic sampling level on the HD font texture when trilinear AA",
        "is on. Takes more source texels per screen pixel along the axis of",
        "maximum change, which recovers sub-pixel edge detail that trilinear",
        "loses to mipmap blurring. 1 = off. Clamped to the GPU's max."
    })
    @Config.RangeInt(min = 1, max = 16)
    public static int fontAnisotropic = 16;

    @Config.Comment({
        "Render drop shadows behind text. Disable to flatten MC's default",
        "1-pixel offset dark copy that's drawn behind most UI strings.",
        "Flips live without a resource reload."
    })
    public static boolean fontDropShadows = true;

    @Config.Comment({
        "Override per-glyph widths from a pack-provided ascii.properties file.",
        "Checked paths: optifine/font/ascii.properties, mcpatcher/font/ascii.properties,",
        "font/ascii.properties. When absent, widths are computed from the PNG as vanilla does."
    })
    public static boolean useFontPropertyWidths = true;

    @Config.Comment({
        "Enable multi-sample anti-aliasing (MSAA) for world geometry.",
        "Requires a GPU that supports multisampled framebuffers."
    })
    public static boolean enableMSAA = false;

    @Config.Comment("MSAA sample count. Clamped to the GPU's reported maximum if higher.")
    @Config.RangeInt(min = 2, max = 8)
    public static int msaaSamples = 4;

    @Config.Comment({
        "Enable FXAA post-process anti-aliasing.",
        "Smooths alpha-test edges (leaves, fences, grass) that MSAA can't touch.",
        "Uses MC's built-in FXAA shader pass."
    })
    public static boolean enableFXAA = false;

    @Config.Comment({
        "Enable Phase 8a post-process pipeline scaffold.",
        "Experimental: currently lifecycle wiring + no-op pass only.",
        "Does not change rendered output yet."
    })
    public static boolean enablePostProcessPipeline = false;

    @Config.Comment({
        "Internal render scale for the post-process pipeline.",
        "1.0 = native resolution; <1.0 renders the world smaller for future upscaling (FSR1, Phase 9a).",
        "Experimental — only consumed when enablePostProcessPipeline is true."
    })
    @Config.RangeDouble(min = 0.5, max = 1.0)
    public static double internalRenderScale = 1.0;

    @Config.Comment({
        "Upscaling algorithm used to resolve the scaled scene target back to native resolution.",
        "bilinear = plain GL_LINEAR blit (cheap, blurry at low scales — Phase 9a.1 baseline).",
        "fsr1     = FSR1-style edge-adaptive spatial upsampling (sharper, Phase 9a.2).",
        "Only consumed when enablePostProcessPipeline is true and internalRenderScale < 1.0."
    })
    public static String upscalerAlgorithm = "bilinear";

    @Config.Comment({
        "FSR1 sharpening strength. 0.0 = no sharpening (pure bilinear behavior),",
        "1.0 = moderate, 1.5 = aggressive (default), 2.0 = very aggressive (may show halos).",
        "Only consumed when upscalerAlgorithm=fsr1."
    })
    @Config.RangeDouble(min = 0.0, max = 2.0)
    public static double fsr1Sharpness = 1.5;

    @Config.Comment({
        "Active upscaler preset name: native, ultra, quality, balanced, performance, or custom.",
        "Choosing a named preset overwrites internalRenderScale + upscalerAlgorithm + fsr1Sharpness.",
        "Editing any of those three directly flips this back to 'custom'."
    })
    public static String upscalerPreset = "custom";

    @Config.Comment({
        "Enable RCAS-style post-upscale sharpening. Runs AFTER the upscaler pass",
        "and operates at native resolution, so it works even at render scale 1.0",
        "(pure sharpening, no upscaling). Complements the upscaler rather than",
        "replacing its internal sharpen."
    })
    public static boolean enableRcasSharpen = false;

    @Config.Comment({
        "RCAS post-upscale sharpening strength. 0.0 = no effect, 1.0 = maximum.",
        "Typical sweet spot is 0.3 — 0.6. Values above 0.8 start to show halos.",
        "Only consumed when enableRcasSharpen is true."
    })
    @Config.RangeDouble(min = 0.0, max = 1.0)
    public static double rcasSharpness = 0.4;

    // ---- HDR pipeline (Phase 8 stretch) ----

    @Config.Comment({
        "Enable HDR (high dynamic range) post-process pipeline. Allocates the",
        "scene + ping-pong color targets as GL_RGBA16F instead of RGBA8, so",
        "intermediate values can exceed [0,1] for proper bloom and tonemap.",
        "Final output is converted back to LDR via the chosen tonemapping",
        "curve before display.",
        "",
        "Distinct from the existing 'enableHDR' lightmap-tonemap toggle in",
        "the Lighting section — that's a CPU lightmap-color shift; this is a",
        "GPU framebuffer-format change.",
        "",
        "Requires Post Pipeline ON and GL 3.0+ (RGBA16F core). Cost: ~2x",
        "memory for scene + ping targets vs LDR pipeline."
    })
    public static boolean enableHDRPipeline = false;

    @Config.Comment({
        "Tonemapping operator applied at the end of the HDR pipeline to",
        "convert HDR scene values into displayable LDR range.",
        "  aces       — ACES Filmic curve (cinematic, slight S-curve).",
        "  reinhard   — classic Reinhard x / (1+x) — soft rolloff, no clipping.",
        "  uncharted2 — Uncharted 2 / Hable curve — punchy highlights.",
        "  linear     — no tonemap, just clamp. Useful for debug.",
        "Only consumed when enableHDRPipeline is true."
    })
    public static String hdrTonemap = "aces";

    @Config.Comment({
        "HDR exposure multiplier applied before tonemapping. 1.0 = neutral.",
        ">1.0 brightens (more highlights into the tonemap roll-off),",
        "<1.0 darkens. Tonemap operators are designed around 1.0 input."
    })
    @Config.RangeDouble(min = 0.1, max = 4.0)
    public static double hdrExposure = 1.0;

    @Config.Comment({
        "Enable bloom (HDR bright-pass + Gaussian blur composite). Highlights",
        "exceeding the threshold below leak into surrounding pixels for a",
        "soft glow on torches, lava, sun, fire, etc.",
        "",
        "Requires enableHDRPipeline ON — bloom needs HDR input to look right",
        "(LDR clamping would crush highlight detail before bloom can extract it)."
    })
    public static boolean enableBloom = false;

    @Config.Comment({
        "Luminance threshold above which a pixel contributes to bloom. 1.0",
        "= only HDR values exceeding LDR range bloom (clean look). Lower",
        "values bleed more of the mid-tones into the glow."
    })
    @Config.RangeDouble(min = 0.0, max = 4.0)
    public static double bloomThreshold = 1.0;

    @Config.Comment("Bloom intensity at composite. 0.0 = invisible, 1.0 = subtle, 2.0 = aggressive.")
    @Config.RangeDouble(min = 0.0, max = 4.0)
    public static double bloomIntensity = 0.6;

    @Config.Comment({
        "FXAA quality level when the post-process pipeline is active.",
        "  low      = 4 search steps, threshold 0.200 — cheapest, coarse.",
        "  medium   = 6 steps, threshold 0.125.",
        "  high     = 8 steps, threshold 0.100 (default).",
        "  ultra    = 12 steps, threshold 0.080.",
        "  extreme  = 24 steps, threshold 0.063 — most refined, most samples.",
        "When the pipeline is OFF, MC's fixed-quality FXAA is used regardless",
        "of this setting (it's only controlled by enableFXAA)."
    })
    public static String fxaaQuality = "high";

    @Config.Comment({
        "Enable temporal anti-aliasing (TAA) — Phase 9c.1 MVP.",
        "Applies sub-pixel jitter to the projection matrix and blends each",
        "frame's render with the previous frame's output for smoother edges",
        "and accumulated sub-pixel detail on static scenes.",
        "",
        "Expected behavior: static scenes get cleaner edges than FXAA alone.",
        "Moving the camera produces visible ghosting — next stage (9c.2) adds",
        "motion vectors to fix that. Use neighborhood color clamping to keep",
        "ghosting manageable in the meantime.",
        "",
        "Requires the post-process pipeline to be ON."
    })
    public static boolean enableTAA = false;

    @Config.Comment({
        "Phase 9c.3-C: per-entity motion vectors. Captures each rendered",
        "entity's screen-space velocity from its tick-to-tick world position",
        "delta and stamps a velocity vector into a half-res MV target. TAA",
        "reads the MV target to reproject history correctly per-entity,",
        "eliminating moving-entity ghosting without per-frame instability.",
        "",
        "BBox-stamp implementation: each entity's AABB is projected and the",
        "covered pixels get the entity's velocity uniform. Approximate (no",
        "per-pixel granularity on entity geometry), but captures the bulk",
        "of the perceptual win without a second per-entity draw pass.",
        "",
        "Supersedes the older Phase 9c.3-A reactive mask for entities that",
        "have valid MV data; the reactive mask remains as fallback for",
        "modded entities/TESRs the BBox stamper can't reach. Requires TAA on."
    })
    public static boolean enableEntityMotionVectors = false;

    @Config.Comment({
        "Phase 9c.3-A: drop TAA history weight on entity silhouettes to kill",
        "moving-entity ghosting. When ON, the world render writes an extra",
        "single-channel mask alongside the colour buffer; entity pixels in",
        "TAA blend with near-zero history (per-frame instability instead of",
        "smear trails). Costs ~5-10% extra GPU memory plus one MRT colour",
        "attachment write per entity fragment. Has no effect when TAA is off.",
        "Modded entities and TileEntities (TESRs) are covered automatically.",
        "Particles deliberately excluded — small footprint, ghost is mild."
    })
    public static boolean enableEntityReactiveMask = true;

    @Config.Comment({
        "TAA history blend weight. Higher = more temporal smoothing but more",
        "ghosting on motion. 0.0 = no history (identity, TAA does nothing),",
        "0.9 = default, 0.95 = maximum smoothing."
    })
    @Config.RangeDouble(min = 0.0, max = 0.95)
    public static double taaHistoryWeight = 0.9;

    @Config.Comment({
        "Auto-scale operating mode (Phase 9a.9 + ext). Three states:",
        "  off        = handler skips all adjustments (manual Render Scale honored).",
        "  normal     = adjusts only internalRenderScale across the 5-tier ladder",
        "               (1.0 -> 0.85 -> 0.75 -> 0.67 -> 0.5). Original 9a.9 behavior.",
        "  aggressive = also manages upscaler algorithm + FXAA quality + FXAA on/off",
        "               at the bottom of the ladder. Squeezes more frames out of",
        "               low-end hardware before scale hits its 0.5x floor.",
        "",
        "Triggers when FPS falls below ~90% of target for 2 seconds (down) or rises",
        "above ~110% (up). Target = min(display refresh, MC FPS limit).",
        "",
        "Requires Post Pipeline ON. Overrides manual values for the settings it manages."
    })
    public static String autoScaleMode = "off";

    @Config.Comment({
        "Borderless windowed fullscreen: replaces exclusive fullscreen with an",
        "undecorated window sized to the desktop. Enables instant alt-tab,",
        "functional external overlays, and multi-monitor cursor movement.",
        "",
        "Trade-off: the game window has NO decorations in windowed mode either",
        "(no title bar, no min/max/close buttons, no resize grips). Drag via",
        "Alt+drag on Windows or move the window by keyboard shortcut.",
        "",
        "REQUIRES RESTART to take effect — LWJGL only reads the undecorated",
        "flag at Display creation time."
    })
    @Config.RequiresMcRestart
    public static boolean borderlessFullscreen = false;

    @Config.Comment({
        "Block Windows Fullscreen Optimizations when in borderless mode.",
        "ON  = window is 1 pixel shorter than the desktop. Windows doesn't",
        "      detect it as fullscreen, so toggling is flicker-free — but the",
        "      taskbar stays visible at the bottom of the screen.",
        "OFF = window matches the desktop exactly. Windows auto-hides the",
        "      taskbar (clean look) but shows a brief desktop flash during",
        "      the DWM compositor transition each time you toggle fullscreen.",
        "",
        "Only consumed when borderlessFullscreen is true. Live-toggleable."
    })
    public static boolean blockFullscreenOptimizations = true;

    @Config.Comment({
        "Enable shader support (Phase 8 stretch goal). When ON, the",
        "ShaderPackManager scans <.minecraft>/shaderpacks/ for packs and",
        "activates the one named by shaderPackName.",
        "",
        "Scaffold ships discovery + properties parsing today; full gbuffer",
        "+ composite execution is still in progress. Activating a pack is",
        "currently visible only as log lines until the rest of the pipeline",
        "lands. Auto-disabled when OptiFine is detected."
    })
    public static boolean enableShaders = false;

    @Config.Comment({
        "Selected shader pack name (directory or .zip filename under",
        "<.minecraft>/shaderpacks/). '(none)' = no pack active.",
        "Honored when enableShaders is on."
    })
    public static String shaderPackName = "(none)";

    @Config.Comment({
        "Drive the active shader pack's gbuffer (per-object draw) programs.",
        "When ON, LDOG binds the pack's gbuffers_* shaders around each world",
        "draw type (terrain, sky, clouds, entities, weather, hand) so the pack",
        "shades the geometry itself — not just the post-process composite chain.",
        "",
        "Opt-in / experimental: v1 renders to a single colour target (no MRT",
        "G-buffer channels) and has no shadow pass yet, so deferred-lighting",
        "packs are only partially driven. Requires enableShaders ON + a pack",
        "that ships gbuffers_* programs. Auto-skipped when OptiFine is detected."
    })
    public static boolean enableShaderGbuffers = false;

    @Config.Comment({
        "Render a sun/moon-POV shadow map for the active shader pack so its",
        "composites can cast real shadows (shadowtex0/1 + shadow* uniforms).",
        "Does a second depth-only render of terrain from the light's point of",
        "view each frame.",
        "",
        "Opt-in / experimental: v1 covers camera-visible terrain only (chunks",
        "behind you may not cast), and the matrices are best-effort — expect to",
        "tune. Requires enableShaderGbuffers ON. Costs an extra terrain pass."
    })
    public static boolean enableShaderShadows = false;

    @Config.Comment({
        "Add a per-vertex normal to the terrain vertex format so shader packs",
        "can light block faces (dot(normal, sun)). Vanilla chunk geometry has",
        "no normals, which leaves every pack's direct-light term at zero.",
        "Applied at startup (restart to change); needs Forge's light pipeline",
        "(forgeLightPipelineEnabled in forge.cfg, the default).",
        "",
        "Off by default, like the rest of the shader-pack path: it changes a",
        "format every mod shares, and Forge refuses to bake a vanilla JSON",
        "model to a BLOCK format that carries a normal, so a mod that bakes",
        "models that way (Railcraft does) crashes the game at startup. Turn it",
        "ON together with enableShaderGbuffers when you use LDOG shader packs",
        "and no such mod is installed."
    })
    @Config.RequiresMcRestart
    public static boolean extendTerrainVertexFormat = false;

    @Config.Comment({
        "Shadow map resolution (square). Higher = crisper shadows, more VRAM",
        "+ fill cost. Only consumed when enableShaderShadows is on."
    })
    @Config.RangeInt(min = 512, max = 8192)
    public static int shaderShadowResolution = 2048;

    @Config.Comment({
        "Half-extent (in blocks) of the orthographic shadow frustum around the",
        "player. Larger = shadows reach further but get coarser. Only consumed",
        "when enableShaderShadows is on."
    })
    @Config.RangeInt(min = 32, max = 512)
    public static int shaderShadowDistance = 160;

    @Config.Comment({
        "Enable custom sky rendering.",
        "Auto-disabled when OptiFine is detected."
    })
    public static boolean enableCustomSky = true;

    @Config.Comment({
        "Enable HD texture support (textures larger than 16x16).",
        "Auto-disabled when OptiFine is detected."
    })
    public static boolean enableHDTextures = true;

    // ---- Performance: Rendering Optimizations ----

    @Config.Comment("Enable chunk rendering optimizations. Runs even alongside OptiFine.")
    public static boolean enableRenderOptimizations = true;

    @Config.Comment({
        "Phase 1 backlog A2: skip block iteration on chunk sections whose",
        "ExtendedBlockStorage is empty (all-air). Vanilla still iterates the",
        "4096 positions and burns 4096 getBlockState calls even when the",
        "result is always AIR. Empty sections have no opaque cubes and no",
        "tile entities, so the visibility graph and TE-collection side",
        "effects produce identical state with a fast-path return.",
        "",
        "Conservative — default on. Off restores vanilla iteration."
    })
    public static boolean skipEmptyChunkSections = true;

    @Config.Comment("Maximum distance (in blocks) at which entities are rendered. 0 = use vanilla behavior.")
    @Config.RangeInt(min = 0, max = 512)
    public static int entityRenderDistance = 64;

    @Config.Comment("Maximum distance (in blocks) at which tile entity special renderers (TESRs) run. 0 = use vanilla behavior.")
    @Config.RangeInt(min = 0, max = 512)
    public static int tileEntityRenderDistance = 64;

    @Config.Comment("Enable frustum culling for particles (skip rendering off-screen particles).")
    public static boolean enableParticleCulling = true;

    @Config.Comment({
        "Soft cap on particles spawned per client tick. 0 = no cap (vanilla).",
        "Set lower (e.g. 200) on low-end systems to prevent FPS spikes during",
        "explosions / mob farms. Vanilla still has a hard 16384-per-layer cap;",
        "this kicks in earlier to keep frame time predictable."
    })
    @Config.RangeInt(min = 0, max = 10000)
    public static int particleSpawnsPerTickLimit = 0;

    // ---- Per-type particle toggles (inspired by OF's per-particle controls) ----
    // Each disables a category of vanilla particles at SPAWN time — no tick or
    // render cost for filtered particles. Hot-toggleable, no reload required.

    @Config.Comment("Enable Firework particles (sparks, starter, overlay glow).")
    public static boolean enableParticleFirework = true;

    @Config.Comment("Enable Portal particles (end portal swirls + enchantment table glyphs).")
    public static boolean enableParticlePortal = true;

    @Config.Comment("Enable Potion-effect particles (beacons, splash potions, witch magic).")
    public static boolean enableParticlePotion = true;

    @Config.Comment("Enable Water particles (splash, bubbles, suspended water dust).")
    public static boolean enableParticleWater = true;

    @Config.Comment("Enable Dripping particles (water/lava drops from blocks above).")
    public static boolean enableParticleDripping = true;

    // ---- Vignette post-process ----

    @Config.Comment({
        "Radial vignette darkening at the edges of the screen.",
        "Cinematic / immersion polish. Multiplicative blend so it never",
        "brightens — only darkens corners + edges.",
        "Requires Post Pipeline ON."
    })
    public static boolean enableVignette = false;

    @Config.Comment({
        "Vignette intensity. 0.0 = no darkening (effectively off),",
        "0.5 = corners dim by 50%, 1.0 = corners go fully black."
    })
    @Config.RangeDouble(min = 0.0, max = 1.0)
    public static double vignetteIntensity = 0.5;

    // ---- Atmosphere: Clouds / Fog / Sky / Weather ----

    @Config.Comment({
        "Override the cloud altitude (Y). -1 = use vanilla default (varies by",
        "dimension). 0..256 = clamp to that Y. Useful for placing clouds below",
        "build limits in skybox builds, or above for cinematic shots.",
        "Live-applied — no reload."
    })
    @Config.RangeInt(min = -1, max = 256)
    public static int cloudHeightOverride = -1;

    @Config.Comment({
        "Fog distance multiplier. 1.0 = vanilla. Lower = closer fog (more",
        "atmospheric), higher = farther fog (more visibility).",
        "Applied to both fog start + end so the gradient stays the same shape."
    })
    @Config.RangeDouble(min = 0.25, max = 4.0)
    public static double fogDistanceMultiplier = 1.0;

    @Config.Comment("Render stars in the night sky. Off saves a small amount of GPU at night.")
    public static boolean enableStars = true;

    @Config.Comment("Sun visual size multiplier. 1.0 = vanilla, 2.0 = double size, 0.5 = half.")
    @Config.RangeDouble(min = 0.25, max = 4.0)
    public static double sunSizeMultiplier = 1.0;

    @Config.Comment("Moon visual size multiplier. 1.0 = vanilla.")
    @Config.RangeDouble(min = 0.25, max = 4.0)
    public static double moonSizeMultiplier = 1.0;

    @Config.Comment({
        "Render rain + snow weather visuals. Off skips the renderRainSnow path",
        "entirely (gameplay weather still happens — wet entities, lightning,",
        "etc. — only the visual particles are skipped). Big FPS win in storms",
        "on lower-end hardware."
    })
    public static boolean enableWeatherRender = true;

    @Config.Comment({
        "Weather (rain/snow) particle density multiplier. 1.0 = vanilla.",
        "Lower values reduce the radius of rain particle generation around the",
        "player, which scales count quadratically — 0.5 ≈ 25% the particles."
    })
    @Config.RangeDouble(min = 0.1, max = 1.0)
    public static double weatherDensity = 1.0;

    @Config.Comment({
        "Biome color blending radius. Vanilla = 1 (3x3 = 9-block average for",
        "grass/foliage/water tinting). 2 = 5x5 (25 blocks), 3 = 7x7 (49 blocks).",
        "Higher = smoother color transitions across biome borders, at the cost",
        "of N² per-pixel work. 2 is usually plenty; 3 only matters on dense",
        "biome boundaries (e.g., desert ↔ jungle)."
    })
    @Config.RangeInt(min = 1, max = 3)
    public static int biomeBlendRadius = 1;

    // ---- Comfort / Cinematic toggles ----

    @Config.Comment("Disable the camera tilt animation when you take damage.")
    public static boolean disableDamageTilt = false;

    @Config.Comment({
        "Disable the red screen vignette flash when damaged.",
        "Note: also disables the worldborder vignette (vanilla draws both",
        "in the same renderVignette method)."
    })
    public static boolean disableHurtVignette = false;

    @Config.Comment("Hide your held items / hand in first-person view.")
    public static boolean hideHand = false;

    @Config.Comment({
        "Force the lightmap to full brightness regardless of actual light level.",
        "Caves and night-time look fully lit. Overrides the lighting-customization",
        "feature when both are on."
    })
    public static boolean enableFullbright = false;

    @Config.Comment("Hide the crosshair / attack indicator. Useful for cinematic shots and screenshots.")
    public static boolean hideCrosshair = false;

    @Config.Comment("Hide the hotbar (action bar). F1 hides the whole HUD; this hides only the hotbar.")
    public static boolean hideHotbar = false;

    @Config.Comment("Hide the experience bar + level number above the hotbar.")
    public static boolean hideExperienceBar = false;

    @Config.Comment("Hide the horse / pig jump-charge bar (when riding a mount that supports jumping).")
    public static boolean hideHorseJumpBar = false;

    @Config.Comment("Hide the floating item name that appears when you swap held items.")
    public static boolean hideHeldItemTooltip = false;

    @Config.Comment({
        "Disable the swirling purple distortion overlay shown while standing",
        "in a nether portal. Gameplay portal-counter still ticks (you'll still",
        "be sent to the nether after the timeout) — only the visual is suppressed."
    })
    public static boolean disablePortalOverlay = false;

    // ---- Info HUD overlays (top-right corner) ----

    @Config.Comment("Show X/Y/Z coordinates HUD overlay (top-right). Hidden when F3 is on.")
    public static boolean showCoordsHud = false;

    @Config.Comment("Show facing direction (N/S/E/W + cardinal axis) in the info HUD.")
    public static boolean showFacingHud = false;

    @Config.Comment("Show in-game time of day (HH:MM clock) in the info HUD.")
    public static boolean showTimeHud = false;

    @Config.Comment("Show current biome name in the info HUD.")
    public static boolean showBiomeHud = false;

    @Config.Comment("Show block + sky light level at the player's feet in the info HUD.")
    public static boolean showLightLevelHud = false;

    @Config.Comment("Show server ping (ms) in the info HUD. Multiplayer only — hidden in singleplayer.")
    public static boolean showPingHud = false;

    @Config.Comment("Show in-game day counter (1 day = 24000 ticks) in the info HUD.")
    public static boolean showDayHud = false;

    @Config.Comment("Show clicks-per-second counter (left + right mouse) in the info HUD.")
    public static boolean showCpsHud = false;

    // ---- Tier A small features ----

    @Config.Comment({
        "Always show advanced item tooltips (the F3+H breakdown — durability,",
        "lore, NBT info on hover). Equivalent to keeping the debug toggle on",
        "without F3 being visible."
    })
    public static boolean advancedTooltipsAlways = false;

    @Config.Comment({
        "Reduce or disable the swirling distortion overlay when under the Nausea",
        "potion effect (also triggered briefly when entering a portal). Cheap UX",
        "win; doesn't affect gameplay timing of effects."
    })
    public static boolean disableNauseaDistortion = false;

    // ---- Tier B HUD hides ----
    // Discrete from the existing 'hide<X>' toggles because these hook through
    // specific profiler-section ordinals inside GuiIngame.renderPlayerStats —
    // separate mixin targets, separate failure modes.

    @Config.Comment("Hide the armor bar above the hotbar.")
    public static boolean hideArmorBar = false;

    @Config.Comment("Hide the hunger bar (food shanks) above the hotbar.")
    public static boolean hideHungerBar = false;

    @Config.Comment("Hide the air bubble bar shown while underwater.")
    public static boolean hideAirBar = false;

    @Config.Comment("Hide boss health bars at the top of the screen (Wither, Ender Dragon, modded bosses).")
    public static boolean hideBossHealthBars = false;

    @Config.Comment({
        "Enable entity LOD (Level of Detail).",
        "Distant entities render less frequently to save GPU work.",
        "64-128 blocks: every other frame. 128+: every 4th frame."
    })
    public static boolean enableEntityLOD = true;

    // ---- Performance: FPS Management ----

    @Config.Comment("Enable FPS reduction when the game window is unfocused or player is AFK.")
    public static boolean enableFpsReducer = true;

    @Config.Comment("Maximum FPS when the game window is unfocused.")
    @Config.RangeInt(min = 1, max = 60)
    public static int unfocusedFpsLimit = 5;

    @Config.Comment("Seconds of inactivity before AFK mode activates. 0 = disable AFK detection.")
    @Config.RangeInt(min = 0, max = 3600)
    public static int afkTimeoutSeconds = 300;

    @Config.Comment("Maximum FPS during AFK mode.")
    @Config.RangeInt(min = 1, max = 60)
    public static int afkFpsLimit = 15;

    // ---- Visual: Water ----

    @Config.Comment("Enable clear water: thins the murky underwater fog. Does not change how water surfaces look (see waterSurfaceOpacity).")
    public static boolean enableClearWater = true;

    @Config.Comment("Underwater fog density used by clear water. 0.0 = almost no fog, 1.0 = vanilla, >1.0 = murkier than vanilla (quadratic scale).")
    @Config.RangeDouble(min = 0.0, max = 10.0)
    public static double waterOpacity = 0.4;

    @Config.Comment({
        "Opacity of water surfaces. 1.0 = vanilla. Lower values make water see-through.",
        "Below 1.0, the depth of the water stops reading: deep water takes on the colour of",
        "the (often shaded) floor under it and a shallow layer of flowing water nearly",
        "vanishes, so a channel of mixed depths looks patchy. Applied when chunks rebuild."
    })
    @Config.RangeDouble(min = 0.0, max = 1.0)
    public static double waterSurfaceOpacity = 1.0;

    @Config.Comment({
        "Enable custom water color tinting.",
        "When enabled, the RGB values below are multiplied with the biome water color."
    })
    public static boolean enableWaterTint = false;

    @Config.Comment("Water red channel multiplier. 1.0 = unchanged, lower = less red.")
    @Config.RangeDouble(min = 0.0, max = 2.0)
    public static double waterTintRed = 0.7;

    @Config.Comment("Water green channel multiplier. 1.0 = unchanged, higher = more green.")
    @Config.RangeDouble(min = 0.0, max = 2.0)
    public static double waterTintGreen = 0.85;

    @Config.Comment("Water blue channel multiplier. 1.0 = unchanged, lower = less saturated blue.")
    @Config.RangeDouble(min = 0.0, max = 2.0)
    public static double waterTintBlue = 0.85;

    // ---- OptiFine Interop (Phase C4) ----
    // Per-feature override mode. String-backed enum; values: "auto", "ldog", "optifine".
    //   auto     = legacy behavior (defer to OF when loaded — safe default).
    //   ldog     = try to disable OF's version via reflective GameSettings write,
    //              then run LDOG's. Falls back to optifine if the disable fails.
    //   optifine = explicitly defer to OF (equivalent to auto when OF loaded).
    // Only consulted when OptiFine is detected. When OF is absent, LDOG runs
    // its own implementation regardless of these values.

    @Config.Comment("OF interop mode for Connected Textures. Values: auto / ldog / optifine.")
    public static String ofModeCTM = "auto";

    @Config.Comment("OF interop mode for Emissive Textures. Values: auto / ldog / optifine.")
    public static String ofModeEmissive = "auto";

    @Config.Comment("OF interop mode for Dynamic Lights. Values: auto / ldog / optifine.")
    public static String ofModeDynamicLights = "auto";

    @Config.Comment("OF interop mode for Custom Sky. Values: auto / ldog / optifine.")
    public static String ofModeCustomSky = "auto";

    @Config.Comment("OF interop mode for HD Textures. Values: auto / ldog / optifine.")
    public static String ofModeHDTextures = "auto";

    @Config.Comment("OF interop mode for Smooth Font. Values: auto / ldog / optifine.")
    public static String ofModeSmoothFont = "auto";

    @Config.Comment("OF interop mode for Shaders. Values: auto / ldog / optifine.")
    public static String ofModeShaders = "auto";

    @Mod.EventBusSubscriber(modid = Tags.MODID)
    private static class EventHandler {

        @SubscribeEvent
        public static void onConfigChanged(ConfigChangedEvent.OnConfigChangedEvent event) {
            if (event.getModID().equals(Tags.MODID)) {
                ConfigManager.sync(Tags.MODID, Config.Type.INSTANCE);
                // Phase C4: drop the cached per-feature OF interop decisions
                // so a mode change picks up on the next frame's shouldHandle()
                // call instead of needing a restart. Cheap (clears 7 enum-map
                // entries) and only runs on actual config-screen save.
                com.limitlessdev.ldog.compat.OptiFineCompat.invalidateCache();
            }
        }
    }
}
