package app.hushmessenger.extension;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.RuntimeShader;
import android.graphics.Shader;
import android.os.Build;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes17.dex */
final class DockLens {
    static final String REFRACTION = "uniform shader scene;\nuniform float2 center;\nuniform float2 extent;\nuniform float2 bounds;\nuniform float depth;\nuniform float amount;\nuniform float zoom;\nuniform float dispersion;\n\nhalf4 main(float2 position) {\n    float2 p = position - center;\n    float radius = min(extent.x, extent.y);\n    float2 spine = float2(clamp(p.x, radius - extent.x, extent.x - radius), 0.0);\n    float2 direction = p - spine;\n    float distance = length(direction);\n    float2 normal = direction / max(distance, 0.01);\n    float edge = clamp(1.0 - (radius - distance) / depth, 0.0, 1.0);\n    float bend = amount * (1.0 - sqrt(max(0.0, 1.0 - edge * edge)));\n    float2 samplePoint = center + p / (1.0 + zoom) - normal * bend;\n    half4 color = scene.eval(clamp(samplePoint, float2(0.5), bounds - float2(0.5)));\n    if (dispersion > 0.0 && edge > 0.0) {\n        float quadrant = (p.x * p.y) / max(extent.x * extent.y, 1.0);\n        float2 fringe = -normal * (bend * dispersion * quadrant);\n        half4 red = scene.eval(clamp(samplePoint + fringe, float2(0.5), bounds - float2(0.5)));\n        half4 orange = scene.eval(clamp(samplePoint + fringe * (2.0 / 3.0), float2(0.5), bounds - float2(0.5)));\n        half4 yellow = scene.eval(clamp(samplePoint + fringe * (1.0 / 3.0), float2(0.5), bounds - float2(0.5)));\n        half4 green = color;\n        half4 cyan = scene.eval(clamp(samplePoint - fringe * (1.0 / 3.0), float2(0.5), bounds - float2(0.5)));\n        half4 blue = scene.eval(clamp(samplePoint - fringe * (2.0 / 3.0), float2(0.5), bounds - float2(0.5)));\n        half4 purple = scene.eval(clamp(samplePoint - fringe, float2(0.5), bounds - float2(0.5)));\n        color = half4((red.r + orange.r + yellow.r) / 3.5 + purple.r / 7.0,\n            orange.g / 7.0 + (yellow.g + green.g + cyan.g) / 3.5,\n            (cyan.b + blue.b + purple.b) / 3.0,\n            (red.a + orange.a + yellow.a + green.a + cyan.a + blue.a + purple.a) / 7.0);\n    }\n    return color;\n}\n";
    private ShaderPass gpu;
    private boolean gpuUnavailable;
    private MeshPass mesh;
    private boolean tabProfile;
    private final Path capsule = new Path();
    private final Path inner = new Path();
    private final RectF band = new RectF();
    private final RectF nextBand = new RectF();

    DockLens() {
    }

    void setTabProfile() {
        this.tabProfile = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [android.graphics.Canvas] */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v8, types: [android.graphics.Canvas] */
    /* JADX WARN: Type inference failed for: r6v0, types: [int] */
    /* JADX WARN: Type inference failed for: r7v0, types: [android.graphics.Canvas] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [int] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v8, types: [app.hushmessenger.extension.DockLens$ShaderPass] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    void draw(Canvas canvas, LiquidGlassCore.BackdropBuffer backdropBuffer, RectF rectF, float f, float f2, float f3, float f4) throws Throwable {
        ?? r7 = canvas;
        if (rectF.width() < 2.0f || rectF.height() < 2.0f) {
            return;
        }
        ?? Save = canvas.save();
        try {
            path(this.capsule, rectF);
            r7.clipPath(this.capsule);
            float fMin = Math.min(rectF.width(), rectF.height()) * 0.5f;
            float fMin2 = Math.min(fMin, Math.max(1.0f, f));
            float fMin3 = Math.min(fMin * (this.tabProfile ? 0.92f : 0.74f), Math.max(0.0f, f2));
            if (Build.VERSION.SDK_INT >= 33 && canvas.isHardwareAccelerated() && backdropBuffer.bitmap() == null && !this.gpuUnavailable) {
                try {
                    if (this.gpu == null) {
                        this.gpu = new ShaderPass();
                    }
                    Save = this.gpu;
                    r7 = canvas;
                    Save.draw(r7, backdropBuffer, rectF, fMin2, fMin3, f3, f4);
                    r7.restoreToCount(Save);
                    return;
                } catch (LinkageError | RuntimeException e) {
                    this.gpuUnavailable = true;
                    this.gpu = null;
                }
            }
            Bitmap bitmap = backdropBuffer.bitmap();
            try {
                if (bitmap != null) {
                    if (this.mesh == null) {
                        this.mesh = new MeshPass();
                    }
                    this.mesh.draw(canvas, bitmap, rectF, fMin2, fMin3, f3);
                } else {
                    drawBands(canvas, backdropBuffer, rectF, fMin2, fMin3, f3);
                }
                r7.restoreToCount(Save);
            } catch (Throwable th) {
                th = th;
                r7.restoreToCount(Save);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            Save = Save;
            r7 = r7;
        }
    }

    private void drawBands(Canvas canvas, LiquidGlassCore.BackdropBuffer backdropBuffer, RectF rectF, float f, float f2, float f3) {
        float fMin = Math.min(f2, Math.min(rectF.width(), rectF.height()) * 0.125f);
        drawMagnified(canvas, backdropBuffer, rectF, 0.0f, f3);
        int i = this.tabProfile ? 24 : 12;
        for (int i2 = i - 1; i2 >= 0; i2--) {
            float f4 = i2;
            float f5 = i;
            float f6 = (f * f4) / f5;
            float f7 = ((i2 + 1) * f) / f5;
            float f8 = 1.0f - ((f4 + 0.5f) / f5);
            this.band.set(rectF);
            this.band.inset(f6, f6);
            this.nextBand.set(rectF);
            this.nextBand.inset(f7, f7);
            if (!this.band.isEmpty() && !this.nextBand.isEmpty()) {
                path(this.capsule, this.band);
                path(this.inner, this.nextBand);
                int iSave = canvas.save();
                canvas.clipPath(this.capsule);
                canvas.clipOutPath(this.inner);
                drawMagnified(canvas, backdropBuffer, rectF, edgeBend(f8, fMin), f3);
                canvas.restoreToCount(iSave);
            }
        }
    }

    private void drawMagnified(Canvas canvas, LiquidGlassCore.BackdropBuffer backdropBuffer, RectF rectF, float f, float f2) {
        int iSave = canvas.save();
        float f3 = 1.0f / (f2 + 1.0f);
        canvas.scale(1.0f / (((f / (rectF.width() * 0.5f)) * (-1.0f)) + f3), 1.0f / (f3 + ((f / (rectF.height() * 0.5f)) * (-1.0f))), rectF.centerX(), rectF.centerY());
        backdropBuffer.drawRaw(canvas);
        canvas.restoreToCount(iSave);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static float edgeBend(float f, float f2) {
        return f2 * (1.0f - ((float) Math.sqrt(Math.max(0.0f, 1.0f - (f * f)))));
    }

    private static void path(Path path, RectF rectF) {
        path.rewind();
        float fMin = Math.min(rectF.width(), rectF.height()) * 0.5f;
        path.addRoundRect(rectF, fMin, fMin, Path.Direction.CW);
    }

    private static final class MeshPass {
        private static final int COLUMNS = 96;
        private static final int ROWS = 32;
        private final float[] xy = new float[6402];
        private final float[] uv = new float[this.xy.length];
        private final short[] faces = new short[18432];
        private final Paint paint = new Paint(2);

        MeshPass() {
            int i = 0;
            for (int i2 = 0; i2 < ROWS; i2++) {
                int i3 = 0;
                while (i3 < COLUMNS) {
                    int i4 = (i2 * 97) + i3;
                    int i5 = i4 + COLUMNS + 1;
                    int i6 = i + 1;
                    this.faces[i] = (short) i4;
                    int i7 = i6 + 1;
                    short s = (short) (i4 + 1);
                    this.faces[i6] = s;
                    int i8 = i7 + 1;
                    short s2 = (short) i5;
                    this.faces[i7] = s2;
                    int i9 = i8 + 1;
                    this.faces[i8] = s;
                    int i10 = i9 + 1;
                    this.faces[i9] = (short) (i5 + 1);
                    this.faces[i10] = s2;
                    i3++;
                    i = i10 + 1;
                }
            }
        }

        void draw(Canvas canvas, Bitmap bitmap, RectF rectF, float f, float f2, float f3) {
            float fWidth = rectF.width() * 0.5f;
            float fHeight = rectF.height() * 0.5f;
            float fMin = Math.min(fWidth, fHeight);
            float f4 = fWidth - fMin;
            float f5 = 1.0f / (f3 + 1.0f);
            float fCenterX = rectF.centerX();
            float fCenterY = rectF.centerY();
            int i = 0;
            for (int i2 = 0; i2 <= ROWS; i2++) {
                float fHeight2 = ((i2 * rectF.height()) / 32.0f) - fHeight;
                int i3 = 0;
                while (i3 <= COLUMNS) {
                    float fWidth2 = ((i3 * rectF.width()) / 96.0f) - fWidth;
                    float fMax = fWidth2 - Math.max(-f4, Math.min(f4, fWidth2));
                    float f6 = fHeight;
                    float f7 = f4;
                    float fSqrt = (float) Math.sqrt((fMax * fMax) + (fHeight2 * fHeight2));
                    float fMax2 = (-DockLens.edgeBend(Math.max(0.0f, Math.min(1.0f, 1.0f - ((fMin - fSqrt) / f))), f2)) / Math.max(fSqrt, 0.01f);
                    this.xy[i] = fCenterX + fWidth2;
                    int i4 = i + 1;
                    this.uv[i] = (fWidth2 * f5) + fCenterX + (fMax * fMax2);
                    this.xy[i4] = fCenterY + fHeight2;
                    i = i4 + 1;
                    this.uv[i4] = (fHeight2 * f5) + fCenterY + (fMax2 * fHeight2);
                    i3++;
                    fHeight = f6;
                    f4 = f7;
                    fWidth = fWidth;
                }
            }
            this.paint.setShader(new BitmapShader(bitmap, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP));
            canvas.drawVertices(Canvas.VertexMode.TRIANGLES, this.xy.length, this.xy, 0, this.uv, 0, null, 0, this.faces, 0, this.faces.length, this.paint);
            this.paint.setShader(null);
        }
    }

    private static final class ShaderPass {
        private RenderEffect effect;
        private final RenderNode filtered;
        private float lastBend;
        private final RectF lastBox;
        private float lastDepth;
        private float lastDispersion;
        private int lastHeight;
        private int lastWidth;
        private float lastZoom;
        private final RuntimeShader shader;

        private ShaderPass() {
            this.shader = new RuntimeShader(DockLens.REFRACTION);
            this.filtered = new RenderNode("MessengerLM capsule lens");
            this.lastBox = new RectF();
        }

        void draw(Canvas canvas, LiquidGlassCore.BackdropBuffer backdropBuffer, RectF rectF, float f, float f2, float f3, float f4) {
            int iWidth = backdropBuffer.width();
            int iHeight = backdropBuffer.height();
            if (this.effect == null || !rectF.equals(this.lastBox) || f != this.lastDepth || f2 != this.lastBend || f3 != this.lastZoom || f4 != this.lastDispersion || iWidth != this.lastWidth || iHeight != this.lastHeight) {
                this.shader.setFloatUniform("center", rectF.centerX(), rectF.centerY());
                this.shader.setFloatUniform("extent", rectF.width() * 0.5f, rectF.height() * 0.5f);
                this.shader.setFloatUniform("bounds", iWidth, iHeight);
                this.shader.setFloatUniform("depth", f);
                this.shader.setFloatUniform("amount", f2);
                this.shader.setFloatUniform("zoom", f3);
                this.shader.setFloatUniform("dispersion", f4);
                this.effect = RenderEffect.createRuntimeShaderEffect(this.shader, "scene");
                this.filtered.setPosition(0, 0, iWidth, iHeight);
                this.filtered.setRenderEffect(this.effect);
                this.lastBox.set(rectF);
                this.lastDepth = f;
                this.lastBend = f2;
                this.lastZoom = f3;
                this.lastDispersion = f4;
                this.lastWidth = iWidth;
                this.lastHeight = iHeight;
            }
            try {
                backdropBuffer.drawRaw(this.filtered.beginRecording(iWidth, iHeight));
                this.filtered.endRecording();
                canvas.drawRenderNode(this.filtered);
            } catch (Throwable th) {
                this.filtered.endRecording();
                throw th;
            }
        }
    }
}
