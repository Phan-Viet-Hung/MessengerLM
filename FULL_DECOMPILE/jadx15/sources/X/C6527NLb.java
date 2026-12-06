package X;

import android.app.Activity;
import android.content.Context;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapMedia;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NLb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6527NLb extends Vuw implements Function0 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final boolean A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6527NLb(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, boolean z) {
        super(0);
        this.$t = i;
        this.A06 = z;
        this.A01 = obj;
        this.A05 = obj4;
        this.A00 = obj6;
        this.A03 = obj2;
        this.A02 = obj3;
        this.A04 = obj5;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0186  */
    public /* bridge */ /* synthetic */ Object invoke() {
        Window window;
        Function0 function0A03;
        switch (this.$t) {
            case 0:
                Long lFRO = ((Ygh) this.A00).FRO();
                if (lFRO != null) {
                    Fv3.A1W(this.A01);
                    if (this.A06) {
                        4HW.A1R(this.A04);
                    }
                    List list = (List) this.A02;
                    LinkedHashSet linkedHashSetA18 = 4HW.A18();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        linkedHashSetA18.add(((Ulg) it.next()).A0A());
                    }
                    C6614NOl.A04((2Vu) this.A05, linkedHashSetA18, 15);
                    C6608NOf.A02((2Vu) this.A03, 50);
                }
                return lFRO;
            case TonePalette.NEUTRAL /* 1 */:
                if (this.A06) {
                    ((5uy) this.A01).A03(ANR.A0i());
                    ((5uy) this.A00).A03(7Bs.A0d());
                } else {
                    ((2np) this.A03).A02();
                    ((2np) this.A02).A02();
                    2np r2 = (2np) this.A04;
                    VelocityTracker velocityTracker = (VelocityTracker) Fv3.A0u(r2);
                    if (velocityTracker != null) {
                        velocityTracker.recycle();
                    }
                    r2.A00();
                    Gb3 gb3 = (Gb3) this.A05;
                    5lx r1 = Gb3.A0F;
                    if (gb3.A09 || gb3.A07) {
                        ((5uy) this.A01).A03(ANR.A0i());
                        ((5uy) this.A00).A03(7Bs.A0d());
                    }
                }
                return C1629L7w.A00(this.A04, 49);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                MsgrQuicksnapMedia msgrQuicksnapMedia = (MsgrQuicksnapMedia) this.A03;
                String str = msgrQuicksnapMedia.A09;
                if (str == null) {
                    str = msgrQuicksnapMedia.A0A;
                }
                2Gk r3 = (2Gk) this.A04;
                Qqe qqe = (Qqe) this.A05;
                long j = Qqe.A0M;
                int iFzs = r3.Fzs(qqe.A00);
                1PS r6 = r3.A0D;
                MigColorScheme migColorScheme = qqe.A06;
                Integer num = 0Rv.A0N;
                String str2 = msgrQuicksnapMedia.A08;
                Object obj = this.A01;
                return RoE.A02((FbUserSession) null, r6, migColorScheme, num, (Integer) null, str, str2, (String) null, C6569NMr.A03(obj, this.A02, 140), new SYX(5, this.A00, obj, qqe), iFzs, true, this.A06);
            case 3:
                if (this.A06) {
                    function0A03 = L75.A04(162);
                } else {
                    Activity activity = (Activity) this.A01;
                    View decorView = null;
                    if (activity != null) {
                        window = activity.getWindow();
                        if (window != null) {
                            decorView = window.getDecorView();
                        }
                    } else {
                        window = null;
                    }
                    if (((C3619Lw0) this.A05).A0D.A0A) {
                        if (window != null) {
                            window.setSoftInputMode(48);
                        }
                        if (decorView != null) {
                            ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = (ViewTreeObserver.OnGlobalLayoutListener) this.A03;
                            08T.A00(decorView, new Vy4(this.A02, this.A04, 2));
                            if (onGlobalLayoutListener != null) {
                                decorView.getViewTreeObserver().addOnGlobalLayoutListener(onGlobalLayoutListener);
                            }
                        }
                    } else {
                        if (decorView != null) {
                            ANR.A1M(this.A00, decorView);
                        }
                        if (window != null) {
                            window.setSoftInputMode(16);
                        }
                    }
                    function0A03 = C1664L9f.A03(this.A00, decorView, 30);
                }
                return Fv3.A0K(function0A03);
            case 4:
                CharSequence charSequence = (CharSequence) this.A00;
                MBU mbu = (MBU) this.A04;
                EnumC4078MAy enumC4078MAy = (EnumC4078MAy) this.A02;
                boolean z = this.A06;
                EnumC4079MAz enumC4079MAz = (EnumC4079MAz) this.A05;
                Function0 function0 = (Function0) this.A01;
                1Rt r0 = (1Rt) this.A03;
                HqD.A1P(charSequence, mbu, enumC4078MAy, enumC4079MAz);
                N07 n07 = new N07();
                n07.A04 = charSequence;
                n07.A02 = mbu;
                n07.A01 = enumC4078MAy;
                n07.A06 = z;
                n07.A03 = enumC4079MAz;
                n07.A05 = function0;
                n07.A00 = r0;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return n07;
            case 5:
                Context contextA06 = Fv3.A06(this.A04);
                InterfaceC6707NSb interfaceC6707NSb = (InterfaceC6707NSb) this.A02;
                C6403NEb c6403NEb = (C6403NEb) this.A00;
                NEU neu = (NEU) this.A03;
                boolean z2 = this.A06;
                C3437Lt3 c3437Lt3 = (C3437Lt3) this.A05;
                C5135MhZ c5135MhZ = C3437Lt3.A0C;
                C5309Mm7 c5309Mm7 = c3437Lt3.A06;
                NTK ntk = c3437Lt3.A07;
                String str3 = c3437Lt3.A04;
                0YG r4 = (0YG) this.A01;
                boolean z3 = AbstractC5276Ml3.A03;
                Fv7.A1X(contextA06, interfaceC6707NSb, c6403NEb, neu);
                csz.A0i(c5309Mm7);
                AbstractC5276Ml3.A01(contextA06, r4, interfaceC6707NSb, c6403NEb, 0Rv.A00, str3, "steps", neu, c5309Mm7, ntk, z2, false);
                return Unit.INSTANCE;
            default:
                Context contextA07 = Fv3.A06(this.A04);
                InterfaceC6707NSb interfaceC6707NSb2 = (InterfaceC6707NSb) this.A02;
                C6403NEb c6403NEb2 = (C6403NEb) this.A00;
                NEU neu2 = (NEU) this.A03;
                boolean z4 = this.A06;
                C3436Lt2 c3436Lt2 = (C3436Lt2) this.A05;
                C5135MhZ c5135MhZ2 = C3436Lt2.A0B;
                C5309Mm7 c5309Mm8 = c3436Lt2.A06;
                NTK ntk2 = c3436Lt2.A07;
                String str4 = c3436Lt2.A04;
                0YG r5 = (0YG) this.A01;
                boolean z5 = AbstractC5276Ml3.A03;
                Fv7.A1X(contextA07, interfaceC6707NSb2, c6403NEb2, neu2);
                csz.A0i(c5309Mm8);
                AbstractC5276Ml3.A01(contextA07, r5, interfaceC6707NSb2, c6403NEb2, 0Rv.A00, str4, "steps", neu2, c5309Mm8, ntk2, z4, false);
                return Unit.INSTANCE;
        }
    }
}
