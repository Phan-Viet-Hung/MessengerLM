package app.hushmessenger.extension;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes17.dex */
final class StudioGlass {
    private StudioGlass() {
    }

    static void attach(Context context, FrameLayout frameLayout, View view, boolean z) {
        frameLayout.addView(new Backdrop(context, z), new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(view, new FrameLayout.LayoutParams(-1, -1));
        view.setBackgroundColor(0);
    }

    static final class ParentMaterials {
        private final ArrayList<View> ancestors = new ArrayList<>();
        private final Matrix consumerGlobal = new Matrix();
        private final Matrix inverse = new Matrix();
        private final Matrix sourceGlobal = new Matrix();
        private final Matrix mapping = new Matrix();

        ParentMaterials() {
        }

        boolean draw(View view, Canvas canvas) {
            this.ancestors.clear();
            try {
                Object parent = view.getParent();
                while (parent instanceof View) {
                    View view2 = (View) parent;
                    if (this.ancestors.size() >= 32) {
                        break;
                    }
                    this.ancestors.add(view2);
                    parent = view2.getParent();
                }
                this.consumerGlobal.reset();
                view.transformMatrixToGlobal(this.consumerGlobal);
                if (this.consumerGlobal.invert(this.inverse)) {
                    boolean z = false;
                    for (int size = this.ancestors.size() - 1; size >= 0; size--) {
                        View view3 = this.ancestors.get(size);
                        this.sourceGlobal.reset();
                        view3.transformMatrixToGlobal(this.sourceGlobal);
                        this.mapping.setConcat(this.inverse, this.sourceGlobal);
                        int iSave = canvas.save();
                        try {
                            canvas.concat(this.mapping);
                            if (view3.getBackground() != null) {
                                view3.getBackground().draw(canvas);
                                z = true;
                            }
                            if (view3 instanceof FrameLayout) {
                                FrameLayout frameLayout = (FrameLayout) view3;
                                if (frameLayout.getChildCount() > 0) {
                                    View childAt = frameLayout.getChildAt(0);
                                    if (childAt instanceof Backdrop) {
                                        ((Backdrop) childAt).draw(canvas);
                                        z = true;
                                    }
                                }
                            }
                            canvas.restoreToCount(iSave);
                        } catch (Throwable th) {
                            canvas.restoreToCount(iSave);
                            throw th;
                        }
                    }
                    this.ancestors.clear();
                    return z;
                }
                this.ancestors.clear();
                return false;
            } catch (Throwable th2) {
                this.ancestors.clear();
                throw th2;
            }
        }
    }

    private static final class Backdrop extends View {
        private final boolean light;
        private final Paint paint;

        Backdrop(Context context, boolean z) {
            super(context);
            this.paint = new Paint(1);
            this.light = z;
            setImportantForAccessibility(2);
        }

        @Override // android.view.View
        protected void onSizeChanged(int i, int i2, int i3, int i4) {
            this.paint.setShader(new LinearGradient(0.0f, 0.0f, Math.max(1, i), Math.max(1, i2), this.light ? new int[]{-788742, -525828, -788742} : new int[]{-15459806, -15723236, -15459806}, (float[]) null, Shader.TileMode.CLAMP));
        }

        @Override // android.view.View
        protected void onDraw(Canvas canvas) {
            canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.paint);
        }
    }
}
