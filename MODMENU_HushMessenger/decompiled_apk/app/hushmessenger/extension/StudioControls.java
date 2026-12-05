package app.hushmessenger.extension;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.Switch;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes17.dex */
final class StudioControls {

    /* JADX INFO: Access modifiers changed from: private */
    interface RunnableTrack {
        void draw(Canvas canvas);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static float unit(float f) {
        return Math.max(0.0f, Math.min(1.0f, f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int blend(int i, int i2, float f) {
        return Color.argb((int) (Color.alpha(i) + ((Color.alpha(i2) - Color.alpha(i)) * f)), (int) (Color.red(i) + ((Color.red(i2) - Color.red(i)) * f)), (int) (Color.green(i) + ((Color.green(i2) - Color.green(i)) * f)), (int) (Color.blue(i) + ((Color.blue(i2) - Color.blue(i)) * f)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static GradientDrawable transparentShape(int i, int i2) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(0);
        gradientDrawable.setSize(i, i2);
        return gradientDrawable;
    }

    static final class Motion implements Choreographer.FrameCallback, View.OnAttachStateChangeListener {
        private long lastTime;
        private boolean running;
        final View view;
        final LiquidGlassCore.Spring press = new LiquidGlassCore.Spring(0.0f);
        final LiquidGlassCore.Spring x = new LiquidGlassCore.Spring(0.0f);
        final LiquidGlassCore.Spring y = new LiquidGlassCore.Spring(0.0f);
        final LiquidGlassCore.Spring scaleX = new LiquidGlassCore.Spring(1.0f);
        final LiquidGlassCore.Spring scaleY = new LiquidGlassCore.Spring(1.0f);
        final LiquidGlassCore.Spring position = new LiquidGlassCore.Spring(0.0f);
        float pressedScale = 1.0f;
        private float positionTarget = Float.NaN;

        Motion(View view) {
            this.view = view;
            this.press.setConfig(1000.0f, 1.0f);
            this.x.setConfig(280.0f, 0.76f);
            this.y.setConfig(280.0f, 0.76f);
            this.scaleX.setConfig(250.0f, 0.6f);
            this.scaleY.setConfig(250.0f, 0.7f);
            this.position.setConfig(1000.0f, 1.0f);
            view.addOnAttachStateChangeListener(this);
        }

        void target(boolean z, float f, float f2) {
            if (!animated()) {
                this.press.snapTo(0.0f);
                this.x.snapTo(0.0f);
                this.y.snapTo(0.0f);
                this.scaleX.snapTo(1.0f);
                this.scaleY.snapTo(1.0f);
                this.view.invalidate();
                return;
            }
            this.press.animateTo(z ? 1.0f : 0.0f);
            LiquidGlassCore.Spring spring = this.x;
            if (!z) {
                f = 0.0f;
            }
            spring.animateTo(f);
            LiquidGlassCore.Spring spring2 = this.y;
            if (!z) {
                f2 = 0.0f;
            }
            spring2.animateTo(f2);
            this.scaleX.animateTo(z ? this.pressedScale : 1.0f);
            this.scaleY.animateTo(z ? this.pressedScale : 1.0f);
            start();
        }

        void moveTo(float f) {
            if (Float.isNaN(this.positionTarget) || !animated()) {
                this.position.snapTo(f);
            } else if (this.positionTarget != f) {
                this.position.animateTo(f);
                start();
            }
            this.positionTarget = f;
        }

        private boolean animated() {
            return this.view.isAttachedToWindow() && ValueAnimator.areAnimatorsEnabled();
        }

        private void start() {
            if (this.running) {
                return;
            }
            this.running = true;
            this.lastTime = 0L;
            Choreographer.getInstance().postFrameCallback(this);
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j) {
            if (!animated()) {
                stop();
                this.view.invalidate();
                return;
            }
            float fMin = this.lastTime == 0 ? 0.008333334f : Math.min(0.032f, (j - this.lastTime) * 1.0E-9f);
            this.lastTime = j;
            boolean zUpdate = this.press.update(fMin) | this.x.update(fMin) | this.y.update(fMin) | this.scaleX.update(fMin) | this.scaleY.update(fMin) | this.position.update(fMin);
            this.view.invalidate();
            if (zUpdate) {
                Choreographer.getInstance().postFrameCallback(this);
            } else {
                this.running = false;
                this.lastTime = 0L;
            }
        }

        void stop() {
            Choreographer.getInstance().removeFrameCallback(this);
            this.running = false;
            this.lastTime = 0L;
            this.press.snapTo(0.0f);
            this.x.snapTo(0.0f);
            this.y.snapTo(0.0f);
            this.scaleX.snapTo(1.0f);
            this.scaleY.snapTo(1.0f);
            this.positionTarget = Float.NaN;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            stop();
        }
    }

    static final class GlassButton extends Button {
        private final LiquidGlassCore.BackdropBuffer backdrop;
        private final DockLens buttonLens;
        private final RectF glassBounds;
        private final Paint glow;
        private final RadialGradient highlight;
        private final Matrix lightMatrix;
        private final StudioGlass.ParentMaterials materials;
        private final Motion motion;
        private boolean opticsUnavailable;
        private final Paint rim;
        private float startX;
        private float startY;
        private final LinearGradient sunlight;

        GlassButton(Context context) {
            super(context);
            this.glow = new Paint(1);
            this.rim = new Paint(1);
            this.materials = new StudioGlass.ParentMaterials();
            this.backdrop = new LiquidGlassCore.BackdropBuffer();
            this.buttonLens = new DockLens();
            this.glassBounds = new RectF();
            this.sunlight = new LinearGradient(0.0f, 0.0f, 1.0f, 1.0f, new int[]{-10341, 956301311, 900061695, -8784}, new float[]{0.0f, 0.35f, 0.7f, 1.0f}, Shader.TileMode.CLAMP);
            this.lightMatrix = new Matrix();
            this.highlight = new RadialGradient(0.0f, 0.0f, 1.0f, new int[]{-922746881, 922746879, 16777215}, new float[]{0.0f, 0.55f, 1.0f}, Shader.TileMode.CLAMP);
            this.motion = new Motion(this);
            this.motion.pressedScale = 1.035f;
        }

        @Override // android.view.View
        public void setPressed(boolean z) {
            boolean zIsPressed = isPressed() ^ z;
            super.setPressed(z);
            if (!zIsPressed || this.motion == null) {
                return;
            }
            this.motion.target(z, 0.0f, 0.0f);
        }

        @Override // android.widget.TextView, android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getActionMasked() == 0) {
                this.startX = motionEvent.getX();
                this.startY = motionEvent.getY();
            }
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (isPressed() && motionEvent.getActionMasked() == 2) {
                this.motion.target(true, motionEvent.getX() - this.startX, motionEvent.getY() - this.startY);
            }
            return zOnTouchEvent;
        }

        @Override // android.view.View
        public void draw(Canvas canvas) {
            if (this.motion == null) {
                super.draw(canvas);
                return;
            }
            float f = getResources().getDisplayMetrics().density;
            int iSave = canvas.save();
            float f2 = 2.0f * f;
            float f3 = (-2.0f) * f;
            canvas.translate(Math.min(f2, Math.max(f3, this.motion.x.getValue() * 0.055f)), Math.min(f2, Math.max(f3, this.motion.y.getValue() * 0.055f)));
            canvas.scale(this.motion.scaleX.getValue(), this.motion.scaleY.getValue(), getWidth() * 0.5f, getHeight() * 0.5f);
            super.draw(canvas);
            float fUnit = StudioControls.unit(this.motion.press.getValue());
            if (fUnit > 0.001f) {
                this.lightMatrix.setScale(getWidth(), getHeight());
                this.sunlight.setLocalMatrix(this.lightMatrix);
                this.rim.setShader(this.sunlight);
                this.rim.setStyle(Paint.Style.STROKE);
                this.rim.setStrokeWidth(f);
                this.rim.setAlpha(Math.round(fUnit * 220.0f));
                float f4 = f * 0.75f;
                float fMin = Math.min(getWidth(), getHeight()) * 0.5f;
                canvas.drawRoundRect(f4, f4, getWidth() - f4, getHeight() - f4, fMin, fMin, this.rim);
            }
            canvas.restoreToCount(iSave);
        }

        @Override // android.view.View
        protected void onDetachedFromWindow() {
            this.backdrop.clear();
            super.onDetachedFromWindow();
        }

        @Override // android.widget.TextView, android.view.View
        protected void onDraw(Canvas canvas) {
            float fUnit = this.motion == null ? 0.0f : StudioControls.unit(this.motion.press.getValue());
            if (!this.opticsUnavailable && canvas.isHardwareAccelerated() && Build.VERSION.SDK_INT >= 33 && getWidth() > 1 && getHeight() > 1) {
                int iSave = canvas.save();
                try {
                    try {
                        Canvas canvasBegin = this.backdrop.begin(canvas, getWidth(), getHeight());
                        canvasBegin.drawColor(0);
                        boolean zDraw = this.materials.draw(this, canvasBegin);
                        this.backdrop.publish();
                        if (zDraw) {
                            this.glassBounds.set(0.0f, 0.0f, getWidth(), getHeight());
                            int iSaveLayerAlpha = canvas.saveLayerAlpha(this.glassBounds, Math.round((35.0f * fUnit) + 18.0f));
                            float f = getResources().getDisplayMetrics().density;
                            this.buttonLens.draw(canvas, this.backdrop, this.glassBounds, f * 12.0f, f * 24.0f, 0.0f, 0.012f);
                            canvas.restoreToCount(iSaveLayerAlpha);
                        }
                    } catch (Throwable th) {
                        canvas.restoreToCount(iSave);
                        throw th;
                    }
                } catch (LinkageError | RuntimeException e) {
                    this.opticsUnavailable = true;
                    this.backdrop.clear();
                }
                canvas.restoreToCount(iSave);
            }
            if (fUnit > 0.001f) {
                float fMax = Math.max(1.0f, getHeight() * 0.5f);
                float f2 = 2.0f * fMax;
                this.lightMatrix.setScale(Math.max(f2, getWidth() * 0.62f), f2);
                this.lightMatrix.postTranslate(Math.max(fMax, Math.min(getWidth() - fMax, this.startX + (this.motion.x.getValue() * 0.4f))), Math.min(fMax, this.startY) * 0.75f);
                this.highlight.setLocalMatrix(this.lightMatrix);
                this.glow.setShader(this.highlight);
                this.glow.setAlpha(Math.round(fUnit * 77.0f));
                canvas.drawRoundRect(0.0f, 0.0f, getWidth(), getHeight(), fMax, fMax, this.glow);
            }
            super.onDraw(canvas);
        }
    }

    private static final class Thumb {
        private final int background;
        private final float density;
        private boolean fallback;
        private final float pressedTrackScale;
        private final int restingTint;
        private final Paint paint = new Paint(1);
        private final LiquidGlassCore.BackdropBuffer source = new LiquidGlassCore.BackdropBuffer();
        private final DockLens lens = new DockLens();
        private final StudioGlass.ParentMaterials materials = new StudioGlass.ParentMaterials();
        private final RectF edge = new RectF();
        private final Matrix matrix = new Matrix();
        private final LinearGradient reflection = new LinearGradient(0.0f, 0.0f, 0.4f, 1.0f, new int[]{-2083, 1627389951, 1894381055, -520095256}, new float[]{0.0f, 0.35f, 0.75f, 1.0f}, Shader.TileMode.CLAMP);

        Thumb(Context context, SettingsUi settingsUi, float f) {
            this.density = context.getResources().getDisplayMetrics().density;
            this.pressedTrackScale = f;
            this.background = settingsUi.light ? -788484 : -15063755;
            this.restingTint = settingsUi.light ? -197121 : -2299658;
        }

        void draw(Canvas canvas, RectF rectF, float f, float f2, int i, int i2, View view, RunnableTrack runnableTrack) {
            boolean z;
            if (rectF.width() < 2.0f || rectF.height() < 2.0f) {
                return;
            }
            float fMin = Math.min(rectF.width(), rectF.height()) * 0.5f;
            if (f > 0.015f && !this.fallback && canvas.isHardwareAccelerated() && Build.VERSION.SDK_INT >= 33) {
                int iSave = canvas.save();
                z = true;
                try {
                    try {
                        Canvas canvasBegin = this.source.begin(canvas, i, i2);
                        canvasBegin.drawColor(this.background);
                        this.materials.draw(view, canvasBegin);
                        int iSave2 = canvasBegin.save();
                        canvasBegin.scale(((this.pressedTrackScale - 0.6666667f) * f) + 0.6666667f, this.pressedTrackScale * f, i * 0.5f, rectF.centerY());
                        runnableTrack.draw(canvasBegin);
                        canvasBegin.restoreToCount(iSave2);
                        this.source.publish();
                        this.lens.draw(canvas, this.source, rectF, 7.0f * f * this.density, 11.0f * f * this.density, 0.0f, 0.023f);
                        canvas.restoreToCount(iSave);
                    } catch (Throwable th) {
                        canvas.restoreToCount(iSave);
                        throw th;
                    }
                } catch (LinkageError | RuntimeException e) {
                    this.fallback = true;
                    this.source.clear();
                    canvas.restoreToCount(iSave);
                    z = false;
                }
            } else {
                z = false;
            }
            this.paint.setShader(null);
            this.paint.setStyle(Paint.Style.FILL);
            this.paint.setColor(this.restingTint);
            this.paint.setAlpha(Math.round((255.0f - ((z ? 239.0f : 65.0f) * f)) * f2));
            if (!z) {
                this.paint.setShadowLayer(this.density * 2.0f, 0.0f, this.density, 1175856955);
            }
            canvas.drawRoundRect(rectF, fMin, fMin, this.paint);
            this.paint.clearShadowLayer();
            this.edge.set(rectF);
            this.edge.inset(this.density * 0.42f, this.density * 0.42f);
            this.matrix.setScale(this.edge.width(), this.edge.height());
            this.matrix.postTranslate(this.edge.left, this.edge.top);
            this.reflection.setLocalMatrix(this.matrix);
            this.paint.setShader(this.reflection);
            this.paint.setAlpha(Math.round(((130.0f * f) + 110.0f) * f2));
            this.paint.setStrokeWidth(this.density * 0.65f);
            this.paint.setStyle(Paint.Style.STROKE);
            canvas.drawRoundRect(this.edge, fMin, fMin, this.paint);
            this.paint.setShader(null);
            this.paint.setStyle(Paint.Style.FILL);
        }

        void clear() {
            this.source.clear();
        }
    }

    static final class GlassSwitch extends Switch {
        private final float density;
        private float downX;
        private float downY;
        private float dragPosition;
        private boolean dragging;
        private float lastX;
        private final Motion motion;
        private final int off;
        private final int on;
        private final RunnableTrack opticalTrack;
        private final Thumb optics;
        private final Paint paint;
        private int pointer;
        private final RectF thumb;
        private final RectF track;

        GlassSwitch(Context context, SettingsUi settingsUi) {
            super(context);
            this.track = new RectF();
            this.thumb = new RectF();
            this.paint = new Paint(1);
            this.opticalTrack = new RunnableTrack() { // from class: app.hushmessenger.extension.StudioControls$GlassSwitch$$ExternalSyntheticLambda0
                @Override // app.hushmessenger.extension.StudioControls.RunnableTrack
                public final void draw(Canvas canvas) {
                    this.f$0.drawTrack(canvas);
                }
            };
            this.pointer = -1;
            this.density = context.getResources().getDisplayMetrics().density;
            this.motion = new Motion(this);
            this.motion.pressedScale = 1.5f;
            this.optics = new Thumb(context, settingsUi, 0.75f);
            this.off = settingsUi.light ? -3747618 : -11838093;
            this.on = settingsUi.light ? -13318311 : -13577896;
            setThumbDrawable(StudioControls.transparentShape(dp(40.0f), dp(24.0f)));
            setTrackDrawable(StudioControls.transparentShape(dp(64.0f), dp(28.0f)));
        }

        private int dp(float f) {
            return Math.round(f * this.density);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void drawTrack(Canvas canvas) {
            float fHeight = this.track.height() * 0.5f;
            this.paint.setColor(StudioControls.blend(this.off, this.on, StudioControls.unit(this.motion.position.getValue())));
            this.paint.setAlpha(isEnabled() ? 255 : 100);
            canvas.drawRoundRect(this.track, fHeight, fHeight, this.paint);
        }

        @Override // android.widget.Switch, android.widget.CompoundButton, android.widget.TextView, android.view.View
        protected void onDraw(Canvas canvas) {
            float f;
            super.onDraw(canvas);
            Motion motion = this.motion;
            if (this.dragging) {
                f = this.dragPosition;
            } else {
                f = isChecked() ? 1.0f : 0.0f;
            }
            motion.moveTo(f);
            float fMin = Math.min(dp(64.0f), Math.max(1.0f, getWidth() - dp(4.0f)));
            float width = getWidth() * 0.5f;
            float height = getHeight() * 0.5f;
            float f2 = fMin * 0.5f;
            this.track.set(width - f2, height - dp(14.0f), width + f2, dp(14.0f) + height);
            drawTrack(canvas);
            float fUnit = StudioControls.unit(this.motion.position.getValue());
            if (getLayoutDirection() == 1) {
                fUnit = 1.0f - fUnit;
            }
            float fDp = this.track.left + dp(22.0f) + (Math.max(0.0f, fMin - dp(44.0f)) * fUnit);
            float fMax = Math.max(-0.14f, Math.min(0.14f, this.motion.position.getVelocity() * 0.025f));
            float fMin2 = Math.min((getWidth() * 0.5f) - dp(1.0f), (dp(20.0f) * this.motion.scaleX.getValue()) / (1.0f - fMax));
            float fDp2 = dp(12.0f) * this.motion.scaleY.getValue() * (1.0f - (fMax * 0.4f));
            float fMax2 = Math.max(dp(1.0f) + fMin2, Math.min((getWidth() - fMin2) - dp(1.0f), fDp));
            this.thumb.set(fMax2 - fMin2, height - fDp2, fMax2 + fMin2, height + fDp2);
            this.optics.draw(canvas, this.thumb, StudioControls.unit(this.motion.press.getValue()), isEnabled() ? 1.0f : 0.55f, getWidth(), getHeight(), this, this.opticalTrack);
        }

        @Override // android.widget.Switch, android.widget.TextView, android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0 && isEnabled()) {
                this.pointer = motionEvent.getPointerId(0);
                float x = motionEvent.getX();
                this.lastX = x;
                this.downX = x;
                this.downY = motionEvent.getY();
                this.dragPosition = isChecked() ? 1.0f : 0.0f;
                this.motion.target(true, 0.0f, 0.0f);
            } else if (this.pointer != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.pointer);
                if (actionMasked == 2 && iFindPointerIndex >= 0 && isEnabled()) {
                    float x2 = motionEvent.getX(iFindPointerIndex);
                    float fAbs = Math.abs(x2 - this.downX);
                    float fAbs2 = Math.abs(motionEvent.getY(iFindPointerIndex) - this.downY);
                    if (!this.dragging && fAbs > fAbs2 && fAbs > ViewConfiguration.get(getContext()).getScaledTouchSlop()) {
                        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                        motionEventObtain.setAction(3);
                        super.onTouchEvent(motionEventObtain);
                        motionEventObtain.recycle();
                        this.dragging = true;
                        if (getParent() != null) {
                            getParent().requestDisallowInterceptTouchEvent(true);
                        }
                    }
                    if (this.dragging) {
                        moveThumb(x2);
                        return true;
                    }
                } else if (actionMasked == 1 || actionMasked == 3 || ((actionMasked == 6 && motionEvent.getActionIndex() == iFindPointerIndex) || iFindPointerIndex < 0)) {
                    boolean z = this.dragging;
                    if (z && actionMasked == 1 && iFindPointerIndex >= 0 && isEnabled()) {
                        moveThumb(motionEvent.getX(iFindPointerIndex));
                        setChecked(this.dragPosition >= 0.5f);
                    }
                    this.pointer = -1;
                    this.dragging = false;
                    this.motion.target(false, 0.0f, 0.0f);
                    if (z) {
                        if (getParent() != null) {
                            getParent().requestDisallowInterceptTouchEvent(false);
                        }
                        return true;
                    }
                }
            }
            return super.onTouchEvent(motionEvent);
        }

        private void moveThumb(float f) {
            this.dragPosition = StudioControls.unit(this.dragPosition + (((getLayoutDirection() == 1 ? -1.0f : 1.0f) * (f - this.lastX)) / Math.max(1.0f, this.track.width() - dp(44.0f))));
            this.lastX = f;
            this.motion.moveTo(this.dragPosition);
        }

        @Override // android.view.View
        protected void onDetachedFromWindow() {
            this.optics.clear();
            this.pointer = -1;
            this.dragging = false;
            super.onDetachedFromWindow();
        }
    }

    static final class GlassSlider extends SeekBar {
        private final int accent;
        private final float density;
        private float downX;
        private float downY;
        private final int inactive;
        private final Motion motion;
        private final RunnableTrack opticalTrack;
        private final Thumb optics;
        private final Paint paint;
        private final RectF rail;
        private final RectF thumb;
        private boolean touching;

        GlassSlider(Context context, SettingsUi settingsUi) {
            super(context);
            this.paint = new Paint(1);
            this.rail = new RectF();
            this.thumb = new RectF();
            this.opticalTrack = new RunnableTrack() { // from class: app.hushmessenger.extension.StudioControls$GlassSlider$$ExternalSyntheticLambda0
                @Override // app.hushmessenger.extension.StudioControls.RunnableTrack
                public final void draw(Canvas canvas) {
                    this.f$0.drawTrack(canvas);
                }
            };
            this.density = context.getResources().getDisplayMetrics().density;
            this.accent = settingsUi.accentFill;
            this.inactive = settingsUi.light ? -2300690 : -12496794;
            this.motion = new Motion(this);
            this.motion.pressedScale = 1.5f;
            this.optics = new Thumb(context, settingsUi, 1.0f);
            setSplitTrack(false);
            setThumb(StudioControls.transparentShape(dp(40.0f), dp(24.0f)));
            setThumbOffset(dp(20.0f));
            setProgressDrawable(new ColorDrawable(0));
            setBackgroundColor(0);
            setPadding(dp(31.0f), dp(8.0f), dp(31.0f), dp(8.0f));
            setMinimumHeight(dp(64.0f));
        }

        int dp(float f) {
            return Math.round(f * this.density);
        }

        float fraction() {
            return (getProgress() - getMin()) / Math.max(1, getMax() - getMin());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void drawTrack(Canvas canvas) {
            float fHeight = this.rail.height() * 0.5f;
            this.paint.setColor(this.inactive);
            canvas.drawRoundRect(this.rail, fHeight, fHeight, this.paint);
            this.paint.setColor(this.accent);
            float fWidth = this.rail.width() * StudioControls.unit(this.motion.position.getValue());
            if (getLayoutDirection() == 1) {
                canvas.drawRoundRect(this.rail.right - fWidth, this.rail.top, this.rail.right, this.rail.bottom, fHeight, fHeight, this.paint);
            } else {
                canvas.drawRoundRect(this.rail.left, this.rail.top, this.rail.left + fWidth, this.rail.bottom, fHeight, fHeight, this.paint);
            }
        }

        @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
        protected synchronized void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            this.motion.moveTo(fraction());
            float fUnit = StudioControls.unit(this.motion.position.getValue());
            if (getLayoutDirection() == 1) {
                fUnit = 1.0f - fUnit;
            }
            float height = getHeight() * 0.5f;
            float f = this.density * 3.0f;
            this.rail.set(getPaddingLeft(), height - f, getWidth() - getPaddingRight(), f + height);
            drawTrack(canvas);
            float fMax = Math.max(-0.18f, Math.min(0.18f, this.motion.position.getVelocity() * 0.06f));
            float fMin = Math.min((dp(20.0f) * this.motion.scaleX.getValue()) / (1.0f - fMax), getWidth() * 0.45f);
            float fMin2 = Math.min(this.density * 12.0f * this.motion.scaleY.getValue() * (1.0f - (fMax * 0.5f)), getHeight() * 0.45f);
            float fMax2 = Math.max(dp(1.0f) + fMin, Math.min((getWidth() - fMin) - dp(1.0f), this.rail.left + (this.rail.width() * fUnit)));
            this.thumb.set(fMax2 - fMin, height - fMin2, fMax2 + fMin, height + fMin2);
            this.optics.draw(canvas, this.thumb, StudioControls.unit(this.motion.press.getValue()), isEnabled() ? 1.0f : 0.58f, getWidth(), getHeight(), this, this.opticalTrack);
        }

        @Override // android.widget.AbsSeekBar, android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0 && isEnabled()) {
                this.downX = motionEvent.getX();
                this.downY = motionEvent.getY();
                this.touching = true;
                this.motion.target(true, 0.0f, 0.0f);
            } else if (actionMasked == 2 && this.touching) {
                float fAbs = Math.abs(motionEvent.getX() - this.downX);
                if (fAbs > Math.abs(motionEvent.getY() - this.downY) * 1.2f && fAbs > ViewConfiguration.get(getContext()).getScaledTouchSlop() && getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
            } else if (actionMasked == 1 || actionMasked == 3) {
                this.touching = false;
                this.motion.target(false, 0.0f, 0.0f);
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(false);
                }
            }
            return super.onTouchEvent(motionEvent);
        }

        @Override // android.widget.ProgressBar, android.view.View
        protected void onDetachedFromWindow() {
            this.optics.clear();
            this.touching = false;
            super.onDetachedFromWindow();
        }
    }

    private StudioControls() {
    }
}
