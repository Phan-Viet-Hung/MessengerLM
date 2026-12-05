package app.hushmessenger.extension;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.RuntimeShader;
import android.os.Build;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
public final class LiquidGlassCore {
    private LiquidGlassCore() {
    }

    public static final class Spring {
        private float target;
        private float value;
        private float velocity;
        private float stiffness = 360.0f;
        private float dampingRatio = 0.76f;

        public Spring(float f) {
            snapTo(f);
        }

        public void setConfig(float f, float f2) {
            this.stiffness = Math.max(80.0f, Math.min(1200.0f, f));
            this.dampingRatio = Math.max(0.35f, Math.min(1.2f, f2));
        }

        public void animateTo(float f) {
            this.target = f;
        }

        public void snapTo(float f) {
            this.target = f;
            this.value = f;
            this.velocity = 0.0f;
        }

        public boolean update(float f) {
            float fMax = Math.max(0.0f, Math.min(0.032f, f));
            int iMax = Math.max(1, (int) Math.ceil(fMax / 0.008f));
            float f2 = fMax / iMax;
            float fSqrt = this.dampingRatio * 2.0f * ((float) Math.sqrt(this.stiffness));
            for (int i = 0; i < iMax; i++) {
                this.velocity += (((-this.stiffness) * (this.value - this.target)) - (this.velocity * fSqrt)) * f2;
                this.value += this.velocity * f2;
            }
            if (Math.abs(this.target - this.value) >= 0.0015f || Math.abs(this.velocity) >= 0.008f) {
                return true;
            }
            this.value = this.target;
            this.velocity = 0.0f;
            return false;
        }

        public float getValue() {
            return this.value;
        }

        public float getVelocity() {
            return this.velocity;
        }
    }

    public static final class BackdropBuffer {
        private Slot backBuffer;
        private Slot frontBuffer;

        private static final class Slot {
            Bitmap bitmap;
            int filteredIndex;
            RenderNode[] filteredPool;
            int height;
            RenderNode source;
            int width;

            private Slot() {
            }
        }

        public Canvas begin(Canvas canvas, int i, int i2) {
            if (i < 1 || i2 < 1) {
                i = 1;
                i2 = 1;
            }
            if (this.backBuffer == null) {
                this.backBuffer = new Slot();
            }
            Slot slot = this.backBuffer;
            slot.width = i;
            slot.height = i2;
            slot.filteredIndex = 0;
            if (Build.VERSION.SDK_INT >= 33 && canvas.isHardwareAccelerated()) {
                if (slot.source == null) {
                    slot.source = new RenderNode("LiquidGlassRaw");
                }
                slot.source.setPosition(0, 0, i, i2);
                slot.bitmap = null;
                return slot.source.beginRecording(i, i2);
            }
            slot.source = null;
            if (slot.bitmap == null || slot.bitmap.getWidth() != i || slot.bitmap.getHeight() != i2) {
                slot.bitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
            }
            slot.bitmap.eraseColor(0);
            return new Canvas(slot.bitmap);
        }

        public void publish() {
            Slot slot = this.backBuffer;
            if (slot == null) {
                return;
            }
            if (slot.source != null && Build.VERSION.SDK_INT >= 29) {
                slot.source.endRecording();
            }
            slot.filteredIndex = 0;
            this.backBuffer = this.frontBuffer;
            this.frontBuffer = slot;
        }

        public void beginFrame() {
            if (this.frontBuffer != null) {
                this.frontBuffer.filteredIndex = 0;
            }
        }

        public void drawRaw(Canvas canvas) {
            Slot slot = this.frontBuffer;
            if (slot == null) {
                return;
            }
            if (slot.source != null && Build.VERSION.SDK_INT >= 29 && canvas.isHardwareAccelerated()) {
                canvas.drawRenderNode(slot.source);
            } else if (slot.bitmap != null) {
                canvas.drawBitmap(slot.bitmap, 0.0f, 0.0f, (Paint) null);
            }
        }

        public void drawFiltered(Canvas canvas, RenderEffect renderEffect) {
            Slot slot = this.frontBuffer;
            if (slot == null || slot.source == null) {
                return;
            }
            if (slot.filteredPool == null) {
                slot.filteredPool = new RenderNode[4];
            }
            int i = slot.filteredIndex;
            slot.filteredIndex = i + 1;
            if (i >= slot.filteredPool.length) {
                slot.filteredPool = (RenderNode[]) Arrays.copyOf(slot.filteredPool, slot.filteredPool.length * 2);
            }
            RenderNode renderNode = slot.filteredPool[i];
            if (renderNode == null) {
                renderNode = new RenderNode("LiquidGlassFiltered" + i);
                slot.filteredPool[i] = renderNode;
            }
            renderNode.setPosition(0, 0, slot.width, slot.height);
            renderNode.beginRecording(slot.width, slot.height).drawRenderNode(slot.source);
            renderNode.endRecording();
            renderNode.setRenderEffect(renderEffect);
            canvas.drawRenderNode(renderNode);
        }

        int width() {
            if (this.frontBuffer == null) {
                return 1;
            }
            return this.frontBuffer.width;
        }

        int height() {
            if (this.frontBuffer == null) {
                return 1;
            }
            return this.frontBuffer.height;
        }

        public Bitmap bitmap() {
            if (this.frontBuffer == null) {
                return null;
            }
            return this.frontBuffer.bitmap;
        }

        public void clear() {
            this.frontBuffer = null;
            this.backBuffer = null;
        }
    }

    public static final class LiquidLens {
        private static final int MESH_X = 30;
        private static final int MESH_Y = 20;
        private Object gpu;
        private boolean gpuFailed;
        public float density = 1.0f;
        public boolean ellipse = false;
        public float innerZoom = 0.12f;
        public float refractionHeightDp = 8.5f;
        public float refractionAmountDp = 13.0f;
        public float bevelLimit = 0.42f;
        public float amountLimit = 0.32f;
        private final Path clip = new Path();
        private final Paint meshPaint = new Paint(3);
        private final float[] mesh = new float[1302];

        /* JADX WARN: Code duplicated, block: B:32:0x0090  */
        /* JADX WARN: Code duplicated, block: B:33:0x0098  */
        /* JADX WARN: Code duplicated, block: B:36:0x00aa  */
        /* JADX WARN: Code duplicated, block: B:37:0x00ae  */
        public void draw(Canvas canvas, BackdropBuffer backdropBuffer, RectF rectF, float f, float f2) throws Throwable {
            Bitmap bitmap;
            Canvas canvas2 = canvas;
            if (f2 <= 0.001f) {
                int iSave = canvas2.save();
                this.clip.reset();
                if (this.ellipse) {
                    this.clip.addOval(rectF, Path.Direction.CW);
                } else {
                    this.clip.addRoundRect(rectF, f, f, Path.Direction.CW);
                }
                canvas2.clipPath(this.clip);
                backdropBuffer.drawRaw(canvas2);
                canvas2.restoreToCount(iSave);
                return;
            }
            if (!this.gpuFailed && Build.VERSION.SDK_INT >= 33 && canvas2.isHardwareAccelerated() && backdropBuffer.bitmap() == null) {
                try {
                    if (this.gpu == null) {
                        this.gpu = new AgslOptical();
                    }
                    try {
                        ((AgslOptical) this.gpu).draw(canvas2, backdropBuffer, rectF, f, f2, this.density, this.ellipse, this.innerZoom, this.refractionHeightDp, this.refractionAmountDp, this.bevelLimit, this.amountLimit);
                        return;
                    } catch (RuntimeException e) {
                        canvas2 = canvas2;
                        this.gpuFailed = true;
                        this.gpu = null;
                        int iSave2 = canvas2.save();
                        this.clip.reset();
                        if (this.ellipse) {
                            this.clip.addOval(rectF, Path.Direction.CW);
                        } else {
                            this.clip.addRoundRect(rectF, f, f, Path.Direction.CW);
                        }
                        canvas2.clipPath(this.clip);
                        bitmap = backdropBuffer.bitmap();
                        if (bitmap == null) {
                            drawMesh(canvas2, bitmap, rectF, f, f2);
                        } else {
                            backdropBuffer.drawRaw(canvas2);
                        }
                        canvas2.restoreToCount(iSave2);
                    }
                } catch (RuntimeException e2) {
                }
            }
            int iSave3 = canvas2.save();
            this.clip.reset();
            if (this.ellipse) {
                this.clip.addOval(rectF, Path.Direction.CW);
            } else {
                this.clip.addRoundRect(rectF, f, f, Path.Direction.CW);
            }
            canvas2.clipPath(this.clip);
            bitmap = backdropBuffer.bitmap();
            if (bitmap == null) {
                drawMesh(canvas2, bitmap, rectF, f, f2);
            } else {
                backdropBuffer.drawRaw(canvas2);
            }
            canvas2.restoreToCount(iSave3);
        }

        private void drawMesh(Canvas canvas, Bitmap bitmap, RectF rectF, float f, float f2) {
            float fSignum;
            float fSignum2;
            float fCenterX = rectF.centerX();
            float fCenterY = rectF.centerY();
            float fWidth = rectF.width() * 0.5f;
            float fHeight = rectF.height() * 0.5f;
            float fMin = Math.min(f, Math.min(fWidth, fHeight));
            float f3 = 1.0f;
            float fMax = Math.max(1.0f, Math.min(Math.min(fWidth, fHeight) * this.bevelLimit, this.refractionHeightDp * this.density * f2));
            float fMin2 = Math.min(rectF.height() * this.amountLimit, this.refractionAmountDp * this.density) * f2;
            int i = 0;
            for (int i2 = 0; i2 <= MESH_Y; i2++) {
                float height = (bitmap.getHeight() * i2) / 20.0f;
                int i3 = 0;
                while (i3 <= MESH_X) {
                    float width = (bitmap.getWidth() * i3) / 30.0f;
                    float f4 = width - fCenterX;
                    float f5 = height - fCenterY;
                    float f6 = f3;
                    float fAbs = Math.abs(f4) - (fWidth - fMin);
                    float fAbs2 = Math.abs(f5) - (fHeight - fMin);
                    float f7 = fCenterX;
                    float f8 = fCenterY;
                    float fMax2 = Math.max(fAbs, 0.0f);
                    float f9 = fWidth;
                    float fMax3 = Math.max(fAbs2, 0.0f);
                    float f10 = fMin;
                    float f11 = fHeight;
                    float fHypot = (float) Math.hypot(fMax2, fMax3);
                    float fMax4 = Math.max(0.0f, f6 - (Math.abs(((Math.min(Math.max(fAbs, fAbs2), 0.0f) + fHypot) - f10) + (0.35f * fMin2)) / (fMax + fMin2)));
                    float fSqrt = (f6 - ((float) Math.sqrt(f6 - (fMax4 * fMax4)))) * fMin2;
                    if (fHypot > 0.001f) {
                        fSignum = (fMax2 / fHypot) * Math.signum(f4);
                        fSignum2 = (fMax3 / fHypot) * Math.signum(f5);
                    } else {
                        fSignum = fAbs > fAbs2 ? Math.signum(f4) : 0.0f;
                        fSignum2 = fAbs > fAbs2 ? 0.0f : Math.signum(f5);
                    }
                    int i4 = i + 1;
                    this.mesh[i] = width + (fSignum * fSqrt) + (f4 * this.innerZoom * f2 * fMax4);
                    i = i4 + 1;
                    this.mesh[i4] = (fSqrt * fSignum2) + height + (f5 * this.innerZoom * f2 * fMax4);
                    i3++;
                    f3 = f6;
                    fCenterX = f7;
                    fCenterY = f8;
                    fWidth = f9;
                    fHeight = f11;
                    fMin = f10;
                }
            }
            canvas.drawBitmapMesh(bitmap, MESH_X, MESH_Y, this.mesh, 0, null, 0, this.meshPaint);
        }

        private static final class AgslOptical {
            private static final String SHADER_CODE = "uniform shader content;\nuniform float2 origin;\nuniform float2 size;\nuniform float radius;\nuniform float progress;\nuniform float density;\nuniform float innerZoom;\nuniform float refH;\nuniform float refAmt;\nuniform float2 sourceSize;\nuniform float2 limits;\nhalf4 sampleSource(float2 p) { return content.eval(clamp(p, float2(0.5), sourceSize - 0.5)); }\nuniform int ellipse;\nfloat sdRoundedRectangle(float2 coord,float2 halfSize,float radius){\n float r=min(radius,min(halfSize.x,halfSize.y));\n float2 cornerCoord=abs(coord)-(halfSize-float2(r));\n return length(max(cornerCoord,0.0))+min(max(cornerCoord.x,cornerCoord.y),0.0)-r;\n}\nfloat2 safeNormalize(float2 v){return length(v)>0.0001?normalize(v):float2(0.0);}\nfloat2 gradSdRoundedRectangle(float2 coord,float2 halfSize,float radius){\n float r=min(radius,min(halfSize.x,halfSize.y));\n float2 cornerCoord=abs(coord)-(halfSize-float2(r));\n if(cornerCoord.x>=0.0||cornerCoord.y>=0.0){\n  float2 outside=max(cornerCoord,0.0);\n  if(length(outside)>0.0001)return sign(coord)*normalize(outside);\n }\n float gradX=step(cornerCoord.y,cornerCoord.x);\n return sign(coord)*float2(gradX,1.0-gradX);\n}\nfloat circleMap(float x){float t=clamp(x,0.0,1.0);return 1.0-sqrt(max(0.0,1.0-t*t));}\nhalf4 main(float2 coord) {\n float2 halfSize = size * 0.5;\n float2 center = origin + halfSize;\n float2 centeredCoord = coord - center;\n float sd = ellipse == 1 ? (length(centeredCoord / halfSize) - 1.0) * min(halfSize.x,halfSize.y) : sdRoundedRectangle(centeredCoord, halfSize, radius);\n float maxBevel = min(halfSize.x, halfSize.y) * limits.x;\n float refractionHeight = max(1.0, min(maxBevel, refH * density * progress));\n float refractionAmount = -min(size.y * limits.y, refAmt * density) * progress;\n float2 baseCoord = center + centeredCoord / (1.0 + innerZoom * progress);\n if (-sd >= refractionHeight) {\n  half4 innerCol = sampleSource(baseCoord);\n  return half4(innerCol.rgb, 1.0);\n }\n sd = min(sd, 0.0);\n float d = circleMap(1.0 - -sd / refractionHeight) * refractionAmount;\n float gradRadius = min(radius * 1.4, min(halfSize.x, halfSize.y));\n float2 grad = ellipse == 1 ? safeNormalize(centeredCoord / (halfSize*halfSize)) : safeNormalize(gradSdRoundedRectangle(centeredCoord, halfSize, gradRadius));\n float2 refractedCoord = baseCoord + d * grad;\n float dispersionIntensity = 0.34 * progress * ((centeredCoord.x * centeredCoord.y) / max(1.0, halfSize.x * halfSize.y) + 0.26 * grad.x * grad.y);\n float2 dispersedCoord = d * grad * dispersionIntensity;\n half4 color = half4(0.0);\n half4 red = sampleSource(refractedCoord + dispersedCoord);\n color.r += red.r / 3.5;\n half4 orange = sampleSource(refractedCoord + dispersedCoord * (2.0 / 3.0));\n color.r += orange.r / 3.5; color.g += orange.g / 7.0;\n half4 yellow = sampleSource(refractedCoord + dispersedCoord * (1.0 / 3.0));\n color.r += yellow.r / 3.5; color.g += yellow.g / 3.5;\n half4 green = sampleSource(refractedCoord);\n color.g += green.g / 3.5;\n half4 cyan = sampleSource(refractedCoord - dispersedCoord * (1.0 / 3.0));\n color.g += cyan.g / 3.5; color.b += cyan.b / 3.0;\n half4 blue = sampleSource(refractedCoord - dispersedCoord * (2.0 / 3.0));\n color.b += blue.b / 3.0;\n half4 violet = sampleSource(refractedCoord - dispersedCoord);\n color.r += violet.r / 7.0; color.b += violet.b / 3.0;\n color.a = 1.0;\n float luma = dot(color.rgb, half3(0.2126, 0.7152, 0.0722));\n color.rgb = clamp(mix(half3(luma), color.rgb, half(1.0 + 0.22 * progress)), half3(0.0), half3(1.0));\n float rimT = circleMap(1.0 - -sd / refractionHeight);\n float dotTL = max(0.0, dot(grad, float2(-0.7071, -0.7071)));\n float ambient = pow(dotTL, 2.2) * 0.11 * progress * rimT;\n color.rgb = clamp(color.rgb * half(1.0 - 0.04 * rimT * progress) + half3(ambient), half3(0.0), half3(1.0));\n return color;\n}";
            private RenderEffect cachedEffect;
            private final Path clip;
            private float lastAmount;
            private float lastAmountLimit;
            private float lastBevelLimit;
            private final RectF lastBox;
            private float lastDensity;
            private boolean lastEllipse;
            private float lastHeight;
            private float lastProgress;
            private float lastRadius;
            private int lastSourceHeight;
            private int lastSourceWidth;
            private float lastZoom;
            private final RuntimeShader shader;

            private AgslOptical() {
                this.shader = new RuntimeShader(SHADER_CODE);
                this.clip = new Path();
                this.lastBox = new RectF();
            }

            void draw(Canvas canvas, BackdropBuffer backdropBuffer, RectF rectF, float f, float f2, float f3, boolean z, float f4, float f5, float f6, float f7, float f8) throws Throwable {
                int i;
                int i2;
                Canvas canvas2 = canvas;
                int iSave = canvas2.save();
                this.clip.reset();
                if (z) {
                    this.clip.addOval(rectF, Path.Direction.CW);
                } else {
                    this.clip.addRoundRect(rectF, f, f, Path.Direction.CW);
                }
                canvas2.clipPath(this.clip);
                try {
                    if (this.cachedEffect != null && this.lastBox.equals(rectF) && this.lastRadius == f && this.lastProgress == f2 && this.lastDensity == f3 && this.lastEllipse == z && this.lastZoom == f4 && this.lastHeight == f5 && this.lastAmount == f6 && this.lastBevelLimit == f7 && this.lastAmountLimit == f8 && this.lastSourceWidth == backdropBuffer.width() && this.lastSourceHeight == backdropBuffer.height()) {
                        i2 = iSave;
                    } else {
                        i2 = iSave;
                        try {
                            this.shader.setFloatUniform("origin", rectF.left, rectF.top);
                            try {
                                this.shader.setFloatUniform("size", Math.max(1.0f, rectF.width()), Math.max(1.0f, rectF.height()));
                                this.shader.setFloatUniform("radius", Math.max(1.0f, f));
                                this.shader.setFloatUniform("progress", Math.max(0.0f, Math.min(1.0f, f2)));
                                this.shader.setFloatUniform("density", f3);
                                this.shader.setFloatUniform("innerZoom", f4);
                                this.shader.setFloatUniform("refH", f5);
                                this.shader.setFloatUniform("refAmt", f6);
                                this.shader.setFloatUniform("limits", f7, f8);
                                this.shader.setFloatUniform("sourceSize", backdropBuffer.width(), backdropBuffer.height());
                                this.shader.setIntUniform("ellipse", z ? 1 : 0);
                                this.cachedEffect = RenderEffect.createRuntimeShaderEffect(this.shader, "content");
                                this.lastBox.set(rectF);
                                this.lastRadius = f;
                                this.lastProgress = f2;
                                this.lastDensity = f3;
                                this.lastEllipse = z;
                                this.lastZoom = f4;
                                this.lastHeight = f5;
                                this.lastAmount = f6;
                                this.lastBevelLimit = f7;
                                this.lastAmountLimit = f8;
                                this.lastSourceWidth = backdropBuffer.width();
                                this.lastSourceHeight = backdropBuffer.height();
                            } catch (Throwable th) {
                                th = th;
                                canvas2 = canvas;
                                i = i2;
                                canvas2.restoreToCount(i);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            i = i2;
                            canvas2.restoreToCount(i);
                            throw th;
                        }
                    }
                    canvas2 = canvas;
                    backdropBuffer.drawFiltered(canvas2, this.cachedEffect);
                    canvas2.restoreToCount(i2);
                } catch (Throwable th3) {
                    th = th3;
                    i = iSave;
                }
            }
        }
    }
}
