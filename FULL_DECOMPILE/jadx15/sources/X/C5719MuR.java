package X;

import android.view.MotionEvent;
import android.view.View;
import java.util.WeakHashMap;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MuR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5719MuR implements 5Uo, 5io {
    public static final WeakHashMap A05 = new WeakHashMap();
    public final 1PS A00;
    public final long A01;
    public final 5nA A02;
    public final boolean A03;
    public final boolean A04;

    public C5719MuR(1PS r3, 5nA r4, boolean z, boolean z2) {
        csz.A0n(r3);
        this.A00 = r3;
        this.A03 = z;
        this.A04 = z2;
        this.A02 = r4;
        this.A01 = AbstractC4473MQy.A00();
    }

    public static final boolean A00(View view, MotionEvent motionEvent) {
        int iA01 = AbstractC1601L6u.A01(view.getContext());
        float f = -iA01;
        return motionEvent.getX() >= f && motionEvent.getY() >= f && motionEvent.getX() < ((float) (view.getWidth() + iA01)) && motionEvent.getY() < ((float) (view.getHeight() + iA01));
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002e  */
    public final boolean A01(1PO r8) {
        MLL mll;
        Runnable runnable;
        View viewA01 = r8.A01();
        5nA r0 = this.A02;
        boolean zA1A = r0 != null ? csz.A1A(r0.A00(r8)) : false;
        int iA05 = AbstractC1601L6u.A05(r8);
        if (iA05 == 0) {
            WeakHashMap weakHashMap = A05;
            MLL mll2 = (MLL) weakHashMap.remove(viewA01);
            if (mll2 != null) {
                Runnable runnable2 = mll2.A00;
                if (runnable2 != null) {
                    viewA01.removeCallbacks(runnable2);
                }
                mll2.A00 = null;
            }
            MLL mll3 = new MLL();
            mll3.A04 = !zA1A;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            weakHashMap.put(viewA01, mll3);
            if (mll3.A04) {
                viewA01.setPressed(true);
                if (this.A04) {
                    long j = this.A01;
                    NA0 na0 = new NA0(mll3, 18k.A10(viewA01));
                    mll3.A00 = na0;
                    viewA01.postDelayed(na0, j);
                    return true;
                }
            }
        } else {
            if (iA05 != 1) {
                if (iA05 == 2) {
                    mll = (MLL) A05.get(viewA01);
                    if (mll != null && mll.A04 && !zA1A && !A00(viewA01, r8.A00())) {
                        mll.A01 = true;
                        runnable = mll.A00;
                        if (runnable != null) {
                            viewA01.removeCallbacks(runnable);
                        }
                        mll.A00 = null;
                        viewA01.setPressed(false);
                    }
                } else if (iA05 == 3) {
                    mll = (MLL) A05.remove(viewA01);
                    if (mll != null) {
                        runnable = mll.A00;
                        if (runnable != null) {
                            viewA01.removeCallbacks(runnable);
                        }
                        mll.A00 = null;
                    }
                    viewA01.setPressed(false);
                }
                return zA1A;
            }
            MLL mll4 = (MLL) A05.remove(viewA01);
            if (mll4 != null) {
                Runnable runnable3 = mll4.A00;
                if (runnable3 != null) {
                    viewA01.removeCallbacks(runnable3);
                }
                mll4.A00 = null;
            }
            viewA01.setPressed(false);
            if (this.A03 && mll4 != null && mll4.A04) {
                if (!zA1A) {
                    if (!mll4.A03 && !mll4.A01 && A00(viewA01, r8.A00())) {
                        viewA01.performClick();
                    }
                    if (!mll4.A02) {
                        return false;
                    }
                }
            } else if (!zA1A) {
                if (mll4 != null) {
                    if (!mll4.A02) {
                    }
                }
                return false;
            }
        }
        return true;
    }

    public Object AiM(5nA r2, Object obj) {
        csz.A0o(obj);
        if (obj instanceof 1PO) {
            return Boolean.valueOf(A01((1PO) obj));
        }
        return null;
    }

    public 5Uo BeA() {
        return this;
    }
}
