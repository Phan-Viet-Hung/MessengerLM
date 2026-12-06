package X;

import android.util.DisplayMetrics;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.WindowManager;
import androidx.recyclerview.widget.LinearLayoutManager;

/* JADX INFO: renamed from: X.MqA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ViewOnTouchListenerC5455MqA implements View.OnTouchListener {
    public float A00;
    public float A01;
    public Integer A02 = 0Rv.A00;
    public boolean A03;
    public float A04;
    public final /* synthetic */ 7iY A05;

    public ViewOnTouchListenerC5455MqA(7iY r2) {
        this.A05 = r2;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0073  */
    /* JADX WARN: Code duplicated, block: B:25:0x0079  */
    /* JADX WARN: Code duplicated, block: B:27:0x007f  */
    /* JADX WARN: Code duplicated, block: B:29:0x008f  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:55:0x010f  */
    /* JADX WARN: Code duplicated, block: B:57:0x0115  */
    /* JADX WARN: Code duplicated, block: B:59:0x011a  */
    /* JADX WARN: Code duplicated, block: B:61:0x011f  */
    /* JADX WARN: Type inference failed for: r4v0, types: [boolean] */
    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z;
        LinearLayoutManager linearLayoutManager;
        ?? A1Q = 18m.A1Q(view, motionEvent);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        7iY r5 = this.A05;
        Object systemService = r5.A0C.getSystemService("window");
        csz.A0t(systemService, ANQ.A00(0));
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        if (defaultDisplay != null) {
            defaultDisplay.getMetrics(displayMetrics);
        }
        int action = motionEvent.getAction();
        float f = displayMetrics.widthPixels;
        float f2 = 0.25f * f;
        if (action == 0) {
            this.A02 = 0Rv.A01;
            this.A03 = false;
            this.A04 = view.getX() - motionEvent.getRawX();
            this.A01 = view.getX();
            this.A00 = motionEvent.getX();
            return false;
        }
        if (action == A1Q) {
            Integer num = this.A02;
            z = this.A03;
            this.A02 = 0Rv.A00;
            this.A03 = false;
            if (z && num == 0Rv.A0C) {
                if (view.getX() - this.A01 < f2) {
                    view.animate().x(this.A01).setDuration(500L).setListener(new C5348Mms(this, view, 3)).start();
                    return false;
                }
                ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                if (motionEvent.getRawX() < f2) {
                    f = 0.0f;
                }
                viewPropertyAnimatorAnimate.x(f).setDuration(500L).setListener(new Nmj(4, view, r5, this)).start();
                return A1Q;
            }
            if (r5.A09) {
                r5.A09 = false;
                7iY.A01(r5);
                return false;
            }
        } else if (action == 2) {
            if (this.A03) {
                r5.A09 = false;
                this.A02 = 0Rv.A00;
                this.A03 = false;
            }
            Integer num2 = this.A02;
            Integer num3 = 0Rv.A00;
            Integer num4 = 0Rv.A01;
            if (num2 == num3) {
                this.A02 = num4;
                this.A04 = view.getX() - motionEvent.getRawX();
                this.A01 = view.getX();
                if (motionEvent.getHistorySize() > A1Q) {
                    this.A00 = motionEvent.getHistoricalX(0);
                    if (r5.A03 != null) {
                        throw 001.A0P();
                    }
                    if (this.A02 == num4) {
                        throw 001.A0Q("Check failed.");
                    }
                    if (motionEvent.getAction() == 2) {
                        throw 001.A0Q("Check failed.");
                    }
                    this.A02 = 0Rv.A0C;
                    if (motionEvent.getX() - this.A00 <= 0.0f) {
                        linearLayoutManager = r5.A03;
                        csz.A0p(linearLayoutManager);
                        if (linearLayoutManager.A25() < r5.A0G.getItemCount() - (A1Q == true ? 1 : 0)) {
                            this.A03 = A1Q;
                        }
                    }
                } else {
                    this.A00 = motionEvent.getX();
                }
            } else if (num2 == num4) {
                if (r5.A03 != null) {
                    throw 001.A0P();
                }
                if (this.A02 == num4) {
                    throw 001.A0Q("Check failed.");
                }
                if (motionEvent.getAction() == 2) {
                    throw 001.A0Q("Check failed.");
                }
                this.A02 = 0Rv.A0C;
                if (motionEvent.getX() - this.A00 <= 0.0f) {
                    linearLayoutManager = r5.A03;
                    csz.A0p(linearLayoutManager);
                    if (linearLayoutManager.A25() < r5.A0G.getItemCount() - (A1Q == true ? 1 : 0)) {
                        this.A03 = A1Q;
                    }
                }
            }
            if (!this.A03 && this.A02 == 0Rv.A0C) {
                float rawX = motionEvent.getRawX() + this.A04;
                float f3 = this.A01;
                if (rawX < f3) {
                    r5.A09 = false;
                    this.A02 = num3;
                    this.A03 = false;
                    rawX = f3;
                } else {
                    r5.A09 = A1Q;
                }
                view.setX(rawX);
                return A1Q;
            }
        } else if (action == 3) {
            Integer num5 = this.A02;
            z = this.A03;
            this.A02 = 0Rv.A00;
            this.A03 = false;
            if (z) {
            }
            if (r5.A09) {
                r5.A09 = false;
                7iY.A01(r5);
                return false;
            }
        }
        return false;
    }
}
