package X;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapMedia;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NMI extends Vuw implements Function0 {
    public final int $t;
    public final int A00;
    public final Object A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NMI(MQ3 mq3, C3639LwL c3639LwL, int i, int i2) {
        super(0);
        this.$t = i2;
        if (19 - i2 != 0) {
            this.A01 = mq3;
            this.A00 = i;
        } else {
            this.A00 = i;
            this.A01 = mq3;
        }
        this.A02 = c3639LwL;
    }

    /* JADX WARN: Code duplicated, block: B:65:0x01fa  */
    public /* bridge */ /* synthetic */ Object invoke() {
        Object objG0G;
        LH3 lh3;
        boolean z;
        C3640LwM c3640LwM;
        switch (this.$t) {
            case 0:
                return C3611Lvs.A03((2Gk) this.A01, ((C3611Lvs) this.A02).A02.A0D.A00, this.A00);
            case TonePalette.NEUTRAL /* 1 */:
                return C3611Lvs.A03((2Gk) this.A01, ((C3611Lvs) this.A02).A02.A0D.A05, this.A00);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return C3611Lvs.A03((2Gk) this.A01, ((C3611Lvs) this.A02).A02.A0D.A06, this.A00);
            case 3:
                return C3611Lvs.A03((2Gk) this.A01, ((C3611Lvs) this.A02).A02.A0D.A07, this.A00);
            case 4:
                NTL ntl = ((1kA) this.A01).A00;
                boolean zE2A = ntl.E2A();
                Object obj = this.A02;
                if (zE2A) {
                    AbstractC1833LGz abstractC1833LGz = (AbstractC1833LGz) obj;
                    objG0G = AbstractC1833LGz.A01(abstractC1833LGz.A00, abstractC1833LGz.A04.ordinal() == 0 ? EnumC4248MHx.SIZE_12 : EnumC4248MHx.SIZE_16, abstractC1833LGz.A01, abstractC1833LGz, ((LH3) abstractC1833LGz).A02);
                    lh3 = abstractC1833LGz;
                } else {
                    LH3 lh4 = (LH3) obj;
                    objG0G = ntl.G0G("render_left_icon_drawable", C6557NMf.A02(lh4, 71));
                    lh3 = lh4;
                }
                Drawable drawable = (Drawable) objG0G;
                return zE2A ? AbstractC1833LGz.A04(drawable, lh3.A02, this.A00) : ntl.G0G("render_left_image_builder", new NMI(this.A00, 7, drawable, lh3));
            case 5:
                AbstractC1833LGz abstractC1833LGz2 = (AbstractC1833LGz) this.A02;
                return AbstractC1833LGz.A03((CallerContext) this.A01, abstractC1833LGz2, abstractC1833LGz2.A04, ((LH3) abstractC1833LGz2).A02, abstractC1833LGz2.A09, this.A00);
            case 6:
                AbstractC1833LGz abstractC1833LGz3 = (AbstractC1833LGz) this.A02;
                int i = this.A00;
                float fA09 = ((C4439MPo) this.A01).A04.A09(abstractC1833LGz3.A04.cornerRadiusAttribute, ((LH3) abstractC1833LGz3).A02);
                9A6 r1 = Fv6.A0j();
                r1.setShape(0);
                r1.setCornerRadius(fA09);
                r1.setColor(i);
                return r1;
            case 7:
                return AbstractC1833LGz.A04((Drawable) this.A01, ((LH3) this.A02).A02, this.A00);
            case 8:
                C3556Luz c3556Luz = (C3556Luz) this.A02;
                String str = c3556Luz.A05;
                if (str != null) {
                    return AbstractC5274Ml0.A01(str, c3556Luz.A06, c3556Luz.A07 != null ? (Function1) this.A01 : null, this.A00, true);
                }
                return null;
            case 9:
                2Gk r2 = (2Gk) this.A01;
                C3538Luh c3538Luh = (C3538Luh) this.A02;
                Fuk fuk = C3538Luh.A07;
                return RlU.A00(r2, c3538Luh.A02.A00, (SkG) null, c3538Luh.A03, (Fuk) null, this.A00, false, false);
            case 10:
                2Gk r3 = (2Gk) this.A01;
                C3538Luh c3538Luh2 = (C3538Luh) this.A02;
                Fuk fuk2 = C3538Luh.A07;
                return RlU.A00(r3, c3538Luh2.A02.A01, (SkG) null, c3538Luh2.A03, (Fuk) null, this.A00, false, false);
            case 11:
                Context context = (Context) this.A01;
                int i2 = this.A00;
                Function0 function0 = ((C2927Lkp) this.A02).A00;
                csz.A0n(context);
                csz.A0f(function0);
                0BZ r4 = Fv7.A0J(context);
                r4.A02(context.getString(2132030379));
                return Fv7.A0D(r4, new C3870M1c(i2, function0), Nc0.A00(54), context.getString(2132030376), 33);
            case 12:
                20X r5 = 1Rt.A02;
                1Rt r0 = Fv7.A0W(r5);
                2JS r8 = 2JS.A04;
                1Rt r6 = 2QL.A06(2QL.A0R(r0, r8));
                2JR r9 = 2JR.A03;
                Object obj2 = this.A01;
                MsgrQuicksnapMedia msgrQuicksnapMedia = (MsgrQuicksnapMedia) this.A02;
                int i3 = this.A00;
                ArrayList arrayListA0z = 001.A0z();
                String str2 = msgrQuicksnapMedia.A0A;
                csz.A0o(str2);
                if (obj2 != null) {
                    c3640LwM = new C3640LwM();
                    c3640LwM.A01 = str2;
                    c3640LwM.A00 = i3;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                } else {
                    c3640LwM = new 98C((Drawable) null, Fv4.A0S(r5, 2J6.A0D()), 0, 0);
                }
                arrayListA0z.add(c3640LwM);
                return new 2IP(r6, (1S9) null, (1S9) null, (2JS) null, r8, r9, (5tT) null, (String) null, arrayListA0z, false);
            case 13:
                C3479Ltj c3479Ltj = (C3479Ltj) this.A02;
                FbUserSession fbUserSession = c3479Ltj.A01;
                if (fbUserSession != null) {
                    return new C3541Luk(fbUserSession, Fv8.A0Q(1Rt.A02, this.A00), c3479Ltj.A03, c3479Ltj.A05, null, false, false);
                }
                return RoE.A02((FbUserSession) null, ((2Gk) this.A01).A0D, c3479Ltj.A02, 0Rv.A00, (Integer) null, c3479Ltj.A04, (String) null, (String) null, L75.A04(90), C6608NOf.A01(140), this.A00, c3479Ltj.A06, true);
            case 14:
                List list = (List) this.A02;
                return AbstractC4478MRd.A00(list, list, (List) this.A01, 4NS.A0N(), this.A00);
            case 15:
                if (18n.A1W(Integer.valueOf(this.A00), (Function1) this.A01)) {
                    z = 18m.A1b((Function0) this.A02) ? false : true;
                }
                return Boolean.valueOf(z);
            case 16:
                CallerContext callerContext = C3518LuN.A05;
                return C3518LuN.A03(Fv3.A06(this.A02), 7Br.A08(this.A01), this.A00);
            case 17:
                Drawable drawableA0C = AbstractC1601L6u.A0C((2Gk) this.A01, ((C2786LiY) this.A02).A00);
                drawableA0C.setTint(this.A00);
                return drawableA0C;
            case 18:
                int i4 = this.A00;
                if (i4 == 0) {
                    return null;
                }
                Drawable drawableA0C2 = AbstractC1601L6u.A0C((2Gk) this.A01, i4);
                Number number = (Number) this.A02;
                if (number == null) {
                    return drawableA0C2;
                }
                drawableA0C2.setColorFilter(new PorterDuffColorFilter(number.intValue(), PorterDuff.Mode.SRC_ATOP));
                return drawableA0C2;
            case 19:
                int i5 = this.A00;
                MQ3 mq3 = (MQ3) this.A01;
                if (i5 <= AbstractC1602L6v.A0C(mq3.A06)) {
                    int iA0C = AbstractC1602L6v.A0C(mq3.A06);
                    C3639LwL c3639LwL = (C3639LwL) this.A02;
                    if (iA0C > i5) {
                        C3639LwL.A0C(mq3, c3639LwL, i5, iA0C);
                        C3639LwL.A0B(mq3);
                    }
                }
                return Unit.INSTANCE;
            case 20:
                MQ3 mq4 = (MQ3) this.A01;
                2np r7 = mq4.A02;
                int i6 = this.A00 + 1;
                AbstractC1600L6t.A1T(r7, i6);
                C3639LwL.A0D(mq4, (C3639LwL) this.A02, (String) Fv3.A0u(mq4.A07), (List) Fv3.A0u(mq4.A08), i6, false);
                C3639LwL.A0B(mq4);
                return Unit.INSTANCE;
            case 21:
                C3021LmL c3021LmL = (C3021LmL) this.A02;
                c3021LmL.A05.invoke(this.A01, Integer.valueOf(this.A00), Integer.valueOf(18k.A0C(c3021LmL.A02)));
                return Unit.INSTANCE;
            case 22:
                Gb1 gb1 = (Gb1) this.A02;
                long j = Gb1.A0F;
                1X3 r10 = gb1.A08;
                C4429MPe c4429MPe = (C4429MPe) this.A01;
                r10.invoke(c4429MPe.A01, Integer.valueOf(this.A00), c4429MPe.A03, c4429MPe.A04);
                return Unit.INSTANCE;
            case 23:
                7HS r11 = ((C3572LvF) this.A02).A03;
                if (r11 != null) {
                    return AbstractC5346Mmq.A0E((2Gk) this.A01, r11, Integer.valueOf(this.A00));
                }
                return null;
            case 24:
                fum fumVar = ((C2817Lj3) this.A02).A02;
                String str3 = ((C4443MPs) this.A01).A04;
                if (str3 == null) {
                    str3 = "";
                }
                Dhg.A1N(str3, fumVar, this.A00);
                return Unit.INSTANCE;
            case 25:
                ((C3172Lom) this.A02).A0B.invoke(((List) this.A01).get(this.A00 - 1));
                return Unit.INSTANCE;
            case 26:
                Number number2 = (Number) this.A01;
                int i7 = this.A00;
                if (number2 == null || number2.intValue() != i7) {
                    C3063Ln1 c3063Ln1 = (C3063Ln1) this.A02;
                    Dhg.A1N(Integer.valueOf(c3063Ln1.A00), c3063Ln1.A05, i7);
                }
                return Unit.INSTANCE;
            case 27:
                return 1Y8.A0B(((C3614Lvv) this.A02).A00, (InterfaceC6708NSc) this.A01, Integer.valueOf(this.A00));
            case 28:
                ((C3112Lno) this.A02).A07.invoke(Integer.valueOf(this.A00), ((C6225N7d) ((InterfaceC6700NRu) this.A01)).A01.A01);
                return Unit.INSTANCE;
            default:
                ((C3112Lno) this.A02).A06.invoke(Integer.valueOf(this.A00), ((C6225N7d) ((InterfaceC6700NRu) this.A01)).A01);
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NMI(int i, int i2, Object obj, Object obj2) {
        super(0);
        this.$t = i2;
        this.A01 = obj;
        this.A00 = i;
        this.A02 = obj2;
    }
}
