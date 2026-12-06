package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.Collections;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: renamed from: X.Ly9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3750Ly9 extends 1Nm {

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A00;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A01;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public 2Qp A02;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public Object A03;

    @Comparable(type = 5)
    @Prop(resType = iHq.A09, varArg = "uri")
    public List A04;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A05;

    public C3750Ly9() {
        super("FrescoVitoSlideshowComponent");
        this.A05 = true;
        this.A04 = Collections.EMPTY_LIST;
    }

    public static final void A04(Resources resources, Uri uri, ContextChain contextChain, TGD tgd, 2Qp r12, Object obj) {
        8fL.A01().Aoh((Rect) null, contextChain, (ViZ) null, tgd.A08(), 8fL.A03().A04(resources, r12, 8f3.A03(uri, (java.util.Map) null), obj), (InterfaceC6733NTb) null, obj);
    }

    public void A0s(1PS r25, 1Oh r26, Object obj) {
        C3799Lyw c3799Lyw = (C3799Lyw) Fv5.A0J(r25);
        TGD tgd = (TGD) obj;
        List list = this.A04;
        int i = this.A01;
        int i2 = this.A00;
        boolean z = this.A05;
        2Qp r11 = this.A02;
        Object obj2 = this.A03;
        ContextChain contextChain = (ContextChain) r25.A0K(ContextChain.class);
        int i3 = c3799Lyw.A00;
        Timer timer = c3799Lyw.A01;
        boolean z2 = c3799Lyw.A02;
        csz.A0o(tgd);
        csz.A0f(list);
        csz.A0q(timer, 13);
        Vkt vktA01 = 8fL.A01();
        int i4 = tgd.A00 - 1;
        int length = ((6AJ) tgd).A04.length;
        AHY ahyA02 = tgd.A02((i4 + length) % length);
        if (ahyA02 == null) {
            throw 001.A0P();
        }
        vktA01.FSm(ahyA02);
        AHY ahyA03 = tgd.A02(tgd.A00);
        if (ahyA03 == null) {
            throw 001.A0P();
        }
        vktA01.FSm(ahyA03);
        vktA01.FSm(tgd.A08());
        tgd.A09();
        tgd.A06(i2);
        Resources resourcesA04 = r25.A04();
        A04(resourcesA04, (Uri) AbstractC1602L6v.A14(list, i3), contextChain, tgd, r11, obj2);
        tgd.A0A();
        tgd.A05();
        int size = list.size();
        if (z) {
            if (z2) {
                return;
            }
            int i5 = (i3 + 1) % size;
            A04(resourcesA04, (Uri) list.get(i5), contextChain, tgd, r11, obj2);
            C6432NFe c6432NFe = new C6432NFe(001.A07(), new NCB(contextChain, tgd, r11, r25, obj2, list, new 2D0(), i5, size));
            tgd.A01 = c6432NFe;
            timer.scheduleAtFixedRate(c6432NFe, i, i + i2);
            return;
        }
        if (z2) {
            TimerTask timerTask = tgd.A01;
            if (timerTask != null) {
                timerTask.cancel();
            }
            if (r25.A01 != null) {
                r25.A0Q(AbstractC1602L6v.A0Y(false), C3750Ly9.class);
            }
        }
    }

    public void A0u(1PS r4, 1Oh r5, Object obj) {
        TGD tgd = (TGD) obj;
        csz.A0n(r4);
        csz.A0o(tgd);
        Vkt vktA01 = 8fL.A01();
        int i = tgd.A00 - 1;
        int length = ((6AJ) tgd).A04.length;
        AHY ahyA02 = tgd.A02((i + length) % length);
        if (ahyA02 == null) {
            throw 001.A0P();
        }
        vktA01.FSm(ahyA02);
        AHY ahyA03 = tgd.A02(tgd.A00);
        if (ahyA03 == null) {
            throw 001.A0P();
        }
        vktA01.FSm(ahyA03);
        vktA01.FSm(tgd.A08());
        tgd.A09();
        if (r4.A01 != null) {
            r4.A0Q(AbstractC1602L6v.A0Y(false), C3750Ly9.class);
        }
    }

    public /* bridge */ /* synthetic */ 2vS A0y() {
        return new C3799Lyw();
    }

    public void A14(1PS r3, 2vS r4) {
        C3799Lyw c3799Lyw = (C3799Lyw) r4;
        Timer timer = new Timer("Fresco Vito slideshow timer");
        c3799Lyw.A00 = 0;
        c3799Lyw.A01 = timer;
        c3799Lyw.A02 = false;
    }

    public boolean A15() {
        return true;
    }

    public 2Gc getMountType() {
        return 2Gc.A01;
    }

    public boolean isEqualivalentTreePropContainer(1PS r4, 1PS r5) {
        if (r4.A0K(ContextChain.class) != null) {
            return r4.A0K(ContextChain.class).equals(r5.A0K(ContextChain.class));
        }
        return r5.A0K(ContextChain.class) == null;
    }

    public boolean isEquivalentProps(1Jx r5) {
        if (this != r5) {
            if (r5 != null && getClass() == r5.getClass()) {
                C3750Ly9 c3750Ly9 = (C3750Ly9) r5;
                Object obj = this.A03;
                Object obj2 = c3750Ly9.A03;
                if (obj != null) {
                    if (obj.equals(obj2)) {
                    }
                } else if (obj2 != null) {
                    return false;
                }
                if (this.A00 == c3750Ly9.A00) {
                    2Qp r1 = this.A02;
                    2Qp r0 = c3750Ly9.A02;
                    if (r1 != null) {
                        if (!r1.equals(r0)) {
                            return false;
                        }
                    } else if (r0 != null) {
                        return false;
                    }
                    if (this.A05 == c3750Ly9.A05 && this.A01 == c3750Ly9.A01) {
                        List list = this.A04;
                        List list2 = c3750Ly9.A04;
                        if (list != null) {
                            if (!list.equals(list2)) {
                                return false;
                            }
                        } else if (list2 != null) {
                            return false;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public boolean isPureRender() {
        return true;
    }

    public Object onCreateMountContent(Context context) {
        Drawable drawableAcX = 8fL.A01().AcX("litho");
        Drawable drawableAcX2 = 8fL.A01().AcX("litho");
        Drawable drawableAcX3 = 8fL.A01().AcX("litho");
        18n.A19(drawableAcX, drawableAcX2);
        csz.A0q(drawableAcX3, 2);
        return new TGD(new Drawable[]{drawableAcX, drawableAcX2, drawableAcX3}, -1);
    }
}
