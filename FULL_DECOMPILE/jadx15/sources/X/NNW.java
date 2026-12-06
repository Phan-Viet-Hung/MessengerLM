package X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapArchive;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapMedia;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.meta.common.monad.railway.Result;
import com.meta.wearable.acdc.sdk.device.common.LinkConnectionJob;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NNW extends Vuw implements Function1 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final boolean A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NNW(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, boolean z) {
        super(1);
        this.$t = i;
        this.A03 = obj2;
        this.A04 = obj4;
        this.A05 = z;
        this.A01 = obj;
        this.A02 = obj5;
        this.A00 = obj3;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:29:0x0155  */
    /* JADX WARN: Code duplicated, block: B:35:0x015f  */
    /* JADX WARN: Code duplicated, block: B:42:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:48:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:64:0x0220  */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws 0Up {
        fum fumVar;
        MGY mgy;
        Object c6605NOc;
        String message;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        ae4 ae4Var;
        switch (this.$t) {
            case 0:
                csz.A0q(obj, 0);
                if (this.A05) {
                    AbstractC1600L6t.A1X(this.A02, obj);
                    ((Function1) this.A04).invoke(Fv4.A0k(this.A00));
                } else {
                    XfU xfU = (XfU) this.A03;
                    if (xfU != null) {
                        xfU.A06();
                    }
                    ((62i) this.A01).A05(0Rv.A00, obj, 0);
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                1R7 r1 = (1R7) obj;
                csz.A0q(r1, 0);
                C3191Lp5 c3191Lp5 = (C3191Lp5) this.A04;
                if (c3191Lp5.A0A == null) {
                    2np r4 = (2np) this.A01;
                    if (Fv7.A1a(r4)) {
                        z = r1.A00().isPressed();
                    }
                    r4.A02();
                    if (c3191Lp5.A0N && this.A00 == null && z && !this.A05) {
                        4HW.A1R(this.A03);
                    } else {
                        ANR.A1M(this.A02, r1);
                    }
                }
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                Throwable th = (Throwable) obj;
                if (th == null || (message = th.getMessage()) == null) {
                    message = "unknown";
                }
                MsgrQuicksnapArchive msgrQuicksnapArchive = (MsgrQuicksnapArchive) this.A00;
                MsgrQuicksnapMedia msgrQuicksnapMedia = msgrQuicksnapArchive.A02;
                0sS.A0L(QJC.A00(126), "Card viewer image load failed: quicksnapMediaId=%s, error=%s, uri=%s", new Object[]{msgrQuicksnapMedia.A06, message, msgrQuicksnapMedia.A0A});
                if (!this.A05) {
                    Sek sek = (Sek) this.A01;
                    Qqh qqh = (Qqh) this.A04;
                    if (SYr.A00(qqh, sek, msgrQuicksnapArchive, (MsgrQuicksnapMedia) this.A02)) {
                        RBd rBd = (RBd) this.A03;
                        String str = msgrQuicksnapArchive.A02.A0A;
                        long j = Qqh.A0a;
                        boolean zA0F = qqh.A08.A0F(qqh.A0D);
                        csz.A0n(str);
                        if (zA0F) {
                            rBd.A01 = str;
                            rBd.A02 = true;
                        } else {
                            rBd.A00.AoS(0SF.A0b("single_archive_image_failed_to_load: ", message));
                        }
                    }
                    long j2 = Qqh.A0a;
                    qqh.A08.A0A(R3Y.A02, qqh.A0D);
                    qqh.A08.A0E(msgrQuicksnapArchive.A07);
                }
                break;
            case 3:
                2J3 r2 = (2J3) obj;
                2JS r23 = Fv3.A0r(r2, 0);
                20X r6 = 1Rt.A02;
                C3004Lm4 c3004Lm4 = (C3004Lm4) this.A04;
                1Rt r3 = Fv3.A0W(r6, c3004Lm4.A00);
                long jA0N = 2J6.A0N();
                1Rt r5 = 2H1.A0h(2H1.A09(r3, jA0N), 1S9.A07(2QH.A04), Fv8.A0n());
                1PX r9 = c3004Lm4.A03.A03;
                csz.A0q(r9, 1);
                1Rt r10 = 2Jv.A01(3FT.A01(20Y.A0B(20Y.A0c(r5, true)), new C5933Mxu(r9), new Object[]{L7B.A06(156), r9}));
                L7B l7bA06 = L7B.A06(151);
                T4r t4r = (T4r) this.A00;
                1Rt r18 = Fv8.A0X(r10, 8fz.A04, new C5923Mxk((2np) this.A03, t4r), new Object[]{t4r}, l7bA06);
                ArrayList arrayListA0z = 001.A0z();
                MigColorScheme migColorScheme = c3004Lm4.A01;
                GD7 gd7 = c3004Lm4.A02;
                1i4 r7 = gd7.A03;
                1zw r8 = gd7.A04;
                2HT r29 = 2HT.A0J;
                1Rt r11 = 2H1.A0M(Fv4.A0S(r6, 2J6.A0Z()), 1S9.A07(2QH.A07));
                MLD mld = c3004Lm4.A03;
                1Rt r12 = 5H5.A05(mld.A00, r11);
                Float fValueOf = Float.valueOf(0.0f);
                1Rt r28 = 2QL.A0Q(r12, (1S9) null, (Float) null, fValueOf, (Float) null);
                GD7 gd8 = c3004Lm4.A02;
                int iOrdinal = gd8.A03.ordinal();
                arrayListA0z.add(new 8zP(ImageView.ScaleType.CENTER_INSIDE, r7, r8, r28, r29, migColorScheme, (iOrdinal == 258 || iOrdinal == 328) ? 0Rv.A01 : 0Rv.A00));
                1Rt r25 = 2QL.A0Q(5H5.A00(mld.A02, r6), (1S9) null, (Float) null, fValueOf, (Float) null);
                ArrayList arrayListA0z2 = 001.A0z();
                2Qm r13 = 2Qk.A04(r2.A00, 0);
                r13.A2S(c3004Lm4.A01);
                Fv4.A1T(r13, r2, gd8.A01);
                r13.A27();
                r13.A2F();
                r13.A0R(0.0f);
                r13.A2J(1);
                7Bt.A1M(r13, arrayListA0z2);
                arrayListA0z.add(new 2IP(r25, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
                2JV r14 = new 2JV(r18, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r23, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                List list = r2.A01;
                Fv4.A1E(r14, r2, (String) null, list);
                Fv4.A1E(new 2JV(Fv7.A0a(C6615NOm.A01(20Y.A02((Drawable) this.A02, 5H5.A03((1PX) this.A01, 20Y.A0F(2H1.A09(Fv3.A0W(r6, c3004Lm4.A00), jA0N), this.A05 ? 100.0f : 0.0f, 50.0f))), r2, c3004Lm4, 13), 2ZT.A0I(r2, c3004Lm4.A02.A00)), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false), r2, (String) null, list);
                break;
            case 4:
                AbstractC4684MZl abstractC4684MZl = (AbstractC4684MZl) obj;
                csz.A0n(abstractC4684MZl);
                boolean zA1T = 001.A1T(abstractC4684MZl.A00());
                2Vu r15 = (2Vu) this.A02;
                Number number = (Number) r15.getValue();
                int i = abstractC4684MZl.A00;
                if (number != null) {
                    z4 = number.intValue() == i;
                }
                if (zA1T && this.A05) {
                    z5 = z4 ? false : true;
                }
                C3580LvN c3580LvN = (C3580LvN) this.A04;
                return C3580LvN.A03((8em) this.A03, (1Rt) this.A00, (1Rt) this.A01, c3580LvN, abstractC4684MZl, new C6631NPc(3, c3580LvN, abstractC4684MZl, r15), z5, c3580LvN.A0M);
            case 5:
                AbstractC4684MZl abstractC4684MZl2 = (AbstractC4684MZl) obj;
                csz.A0n(abstractC4684MZl2);
                boolean zA1T2 = 001.A1T(abstractC4684MZl2.A00());
                2Vu r16 = (2Vu) this.A02;
                Number number2 = (Number) r16.getValue();
                int i2 = abstractC4684MZl2.A00;
                if (number2 != null) {
                    z2 = number2.intValue() == i2;
                }
                if (zA1T2 && this.A05) {
                    z3 = z2 ? false : true;
                }
                C3581LvO c3581LvO = (C3581LvO) this.A04;
                return C3581LvO.A03((8em) this.A03, (1Rt) this.A00, (1Rt) this.A01, c3581LvO, abstractC4684MZl2, new C6631NPc(5, c3581LvO, abstractC4684MZl2, r16), z3, c3581LvO.A0M);
            case 6:
                C1697LAn c1697LAn = (C1697LAn) obj;
                csz.A0q(c1697LAn, 0);
                List<C4760MbC> list2 = (List) this.A02;
                boolean z6 = this.A05;
                2D0 r17 = (2D0) this.A03;
                1xf r19 = (1xf) this.A00;
                Object obj2 = this.A01;
                for (C4760MbC c4760MbC : list2) {
                    String strA15 = c4760MbC.A01;
                    if (z6) {
                        Integer num = c4760MbC.A00;
                        if (num == 0Rv.A0C) {
                            Set set = C3554Lux.A09;
                            c6605NOc = C6615NOm.A04(obj2, r17, 113);
                        } else if (num == 0Rv.A0N) {
                            Set set2 = C3554Lux.A09;
                            c6605NOc = new C6605NOc(15, r19, r17, obj2);
                        }
                        strA15 = QJb.A15("\n", "", "", QJb.A1a(QJX.A14(strA15, new char[]{'\n'}, 0)), C6612NOj.A03(c6605NOc, 112));
                    }
                    Integer num2 = c4760MbC.A00;
                    Set set3 = C3554Lux.A09;
                    switch (num2.intValue()) {
                        case 0:
                            mgy = MGY.A0X;
                            break;
                        case TonePalette.NEUTRAL /* 1 */:
                            mgy = MGY.A0Z;
                            break;
                        case TonePalette.NEUTRAL_VARIANT /* 2 */:
                            mgy = MGY.A0c;
                            break;
                        case 3:
                            mgy = MGY.A0W;
                            break;
                        case 4:
                            mgy = MGY.A0Y;
                            break;
                        case 5:
                            mgy = MGY.A0a;
                            break;
                        case 6:
                            mgy = MGY.A0b;
                            break;
                        default:
                            throw 18k.A1A();
                    }
                    MUV.A00(c1697LAn, mgy, new NOJ(strA15, 19));
                    int i3 = r17.element;
                    boolean z7 = false;
                    int i4 = 0;
                    for (int i5 = 0; i5 < strA15.length(); i5++) {
                        if (strA15.charAt(i5) == '\n') {
                            i4++;
                        }
                    }
                    r17.element = i3 + i4;
                    if ((r19.element || QJX.A1B(strA15, '\n')) && QJX.A19(QJX.A0p(strA15, strA15, '\n'))) {
                        z7 = true;
                    }
                    r19.element = z7;
                }
                break;
            case 7:
                1Pm.A00();
                1Pm.A00();
                AoM aoMA0u = AbstractC1601L6u.A0u(C3606Lvn.A0M);
                AbstractC5256Mki.A01((2Gk) this.A01, aoMA0u);
                C3606Lvn c3606Lvn = (C3606Lvn) this.A04;
                aoMA0u.A05(c3606Lvn.A00);
                aoMA0u.A03();
                List list3 = (List) this.A02;
                ArrayList arrayListA0z3 = 001.A0z();
                Iterator it = list3.iterator();
                while (it.hasNext()) {
                    String str2 = ((C4843Mca) it.next()).A0B;
                    if (str2 != null) {
                        arrayListA0z3.add(str2);
                    }
                }
                if (!arrayListA0z3.isEmpty() && (fumVar = c3606Lvn.A0E) != null) {
                    fumVar.invoke(arrayListA0z3, new NPS(this.A00, 9));
                }
                break;
            default:
                anY any = (anY) obj;
                csz.A0q(any, 0);
                if (((AtomicBoolean) this.A01).compareAndSet(false, true)) {
                    LinkConnectionJob linkConnectionJob = (LinkConnectionJob) this.A04;
                    bJW bjw = linkConnectionJob.A05;
                    UUID uuid = (UUID) this.A02;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    Zx5 zx5 = linkConnectionJob.A07;
                    UUID uuid2 = zx5.A02;
                    int i6 = zx5.A00;
                    int i7 = linkConnectionJob.A01;
                    csz.A0q(uuid, 0);
                    csz.A0f(uuid2);
                    bJW.A02(ads.A0D, bjw, uuid2, uuid, i6, i7, jCurrentTimeMillis);
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    UUID uuid3 = zx5.A02;
                    int i8 = zx5.A00;
                    csz.A0f(uuid3);
                    bJW.A02(ads.A01, bjw, uuid3, uuid, i8, i7, jCurrentTimeMillis2);
                    long jCurrentTimeMillis3 = System.currentTimeMillis();
                    UUID uuid4 = zx5.A02;
                    int i9 = zx5.A00;
                    boolean z8 = this.A05;
                    String str3 = z8 ? "MAIN link" : "READY link";
                    csz.A0f(uuid4);
                    bJW.A01(ads.A02, bjw, (Integer) null, str3, uuid4, uuid, i9, i7, jCurrentTimeMillis3);
                    8Zh r20 = 8Zh.A00;
                    String str4 = linkConnectionJob.A0A;
                    r20.d(str4, 001.A0j("] Link setup is complete", 001.A0t(uuid, "[session=")));
                    cNy cny = (cNy) this.A03;
                    5Bx r21 = (5Bx) this.A00;
                    r20.i(str4, 001.A0j("] Link is fully set up, encrypted, and ready to use", 001.A0t(uuid, "[session=")));
                    if (z8) {
                        b70 b70Var = any.A01;
                        bsj bsjVar = any.A02;
                        try {
                            bMb bmb = linkConnectionJob.A03;
                            bmb.A0D(b70Var, bsjVar);
                            bmb.A0F();
                            bmb.A0G();
                            aZ4 az4 = linkConnectionJob.A06;
                            Zys zys = new Zys(001.A0j(" using airshield with StreamSecurer", 001.A0t(az4, "The device is securely connected and authenticated over ")), 1016, 0Rv.A00);
                            linkConnectionJob.A0C.invoke(new Zyg(zys, az4));
                            linkConnectionJob.A08.A02(zys, az4, 0Rv.A0N);
                            ae4Var = ae4.A01;
                        } catch (IllegalStateException e) {
                            r20.e(str4, 001.A0j("] Failed to attach secure link to main pipeline", 001.A0t(uuid, "[session=")), e);
                            LinkConnectionJob.A02(new Zys(18n.A0W(" link to main pipeline: ", e.getMessage(), 001.A0t(linkConnectionJob.A06, "Failed to attach secure ")), 1041, 0Rv.A01), linkConnectionJob, cny, r21);
                        }
                    } else {
                        ae4Var = ae4.A02;
                    }
                    cP1 cp1 = linkConnectionJob.A02;
                    UUID txUUID = cp1.isLinkSwitchingEnabled() ? cp1.getTxUUID() : any.A00.getTxUUID();
                    UUID rxUUID = cp1.isLinkSwitchingEnabled() ? cp1.getRxUUID() : any.A00.getRxUUID();
                    C6016MzQ c6016MzQ = new C6016MzQ();
                    C6016MzQ c6016MzQ2 = new C6016MzQ();
                    csz.A0q(txUUID, 0);
                    csz.A0q(rxUUID, 1);
                    C2516LdR c2516LdR = new C2516LdR();
                    c2516LdR.A04 = txUUID;
                    c2516LdR.A03 = rxUUID;
                    c2516LdR.A01 = c6016MzQ;
                    c2516LdR.A00 = c6016MzQ2;
                    c2516LdR.A02 = ae4Var;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    r21.resumeWith(new Result(true, new ZyK(any.A01, c2516LdR, cny)));
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
