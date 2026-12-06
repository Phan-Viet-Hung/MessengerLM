package X;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import androidx.compose.runtime.MutableState;
import app.hushmessenger.extension.LocalPins;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Klt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0602Klt extends Vuw implements Function1 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final boolean A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0602Klt(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, boolean z) {
        super(1);
        this.$t = i;
        this.A05 = obj4;
        this.A00 = obj;
        this.A01 = obj2;
        this.A03 = obj3;
        this.A04 = obj5;
        this.A06 = z;
        this.A02 = obj6;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0098  */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        boolean z;
        Object obj2;
        switch (this.$t) {
            case 0:
                1R5 r3 = (1R5) obj;
                Fv4.A1H((2Vu) this.A01, r3.A01);
                ((AtomicBoolean) Fv3.A0w(this.A00)).set(r3.A01);
                if (r3.A01) {
                    4HW.A1R(this.A05);
                    obj2 = this.A03;
                } else {
                    obj2 = this.A06 ? this.A04 : this.A02;
                }
                ANR.A1M(obj2, r3);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                MXN mxn = (MXN) obj;
                csz.A0n(mxn);
                IzS izS = (IzS) this.A05;
                boolean z2 = mxn.A01;
                boolean z3 = this.A06;
                VtS vtS = (VtS) this.A00;
                Ujp ujp = izS.A02;
                2Vu r11 = (2Vu) this.A03;
                Iterable iterable = (Iterable) r11.getValue();
                String str = (String) Fv3.A0w(this.A02);
                2Vu r1 = (2Vu) this.A01;
                boolean z4 = true;
                if (z3) {
                    z = z2;
                }
                C0596Kln.A00(r1, 5, z);
                List list = (List) r11.getValue();
                if (list != null) {
                    boolean zContains = list.contains("gaming_user_picture");
                    if (z) {
                        if (!zContains) {
                            list.add("gaming_user_picture");
                        }
                    } else if (zContains) {
                        list.remove("gaming_user_picture");
                    }
                }
                ArrayList arrayListA11 = 001.A11(QJb.A1L(iterable));
                if (!z3 || !z2) {
                    if (arrayListA11.contains("gaming_user_picture")) {
                        arrayListA11.remove("gaming_user_picture");
                    }
                    if (!z3 || !z2) {
                        z4 = false;
                    }
                } else if (!arrayListA11.contains("gaming_user_picture")) {
                    arrayListA11.add("gaming_user_picture");
                }
                ujp.A00(vtS, str, arrayListA11, z4);
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                boolean zA1V = 001.A1V(obj);
                K3E k3e = (K3E) this.A05;
                Context context = (Context) this.A00;
                if (!zA1V) {
                    FbUserSession fbUserSession = k3e.A00;
                    ThreadKey threadKey = (ThreadKey) this.A03;
                    Object obj3 = this.A04;
                    boolean z5 = this.A06;
                    Number number = (Number) this.A02;
                    DialogInterface.OnClickListener onClickListener = (DialogInterface.OnClickListener) this.A01;
                    long jA0E = 18k.A0E(19I.A00(k3e.A03));
                    long jLongValue = number != null ? number.longValue() : threadKey.A13();
                    if (!threadKey.A1J()) {
                        ((InterfaceC0750Kp1) 19I.A0F(k3e.A08)).FL1(threadKey, new C0584Klb(context, onClickListener, fbUserSession, k3e, ((JtA) 19I.A0F(k3e.A05)).A00(fbUserSession, 0Rv.A0C), jLongValue, z5), jLongValue, jA0E);
                    } else if (obj3 == 22K.A07) {
                        MailboxFeature mailboxFeatureA0r = HqC.A0r(k3e.A06);
                        KUC kuc = KUC.A00;
                        KUD kud = KUD.A00;
                        5He r2 = mailboxFeatureA0r.mMailboxApiHandleMetaProvider.Amp(0);
                        MailboxFutureImpl mailboxFutureImplA03 = 390.A03(r2);
                        MailboxFutureImpl mailboxFutureImplA05 = 390.A05(r2, kud);
                        mailboxFutureImplA03.FnP(kuc);
                        Fv8.A1P(mailboxFutureImplA03, mailboxFutureImplA05, r2, new KSM(5, jLongValue, jA0E, mailboxFutureImplA05, mailboxFeatureA0r, mailboxFutureImplA03));
                    }
                } else if (!LocalPins.pinFull(this.A03)) {
                    DialogInterface.OnClickListener onClickListener2 = (DialogInterface.OnClickListener) this.A01;
                    boolean z6 = this.A06;
                    Number number2 = (Number) this.A02;
                    ThreadKey threadKey2 = (ThreadKey) this.A03;
                    int i = 2132028095;
                    int i2 = 2132028094;
                    if (k3e.A09) {
                        i = 2132028092;
                        i2 = 2132028091;
                    }
                    K3E.A00((Activity) null, context, onClickListener2, k3e, i, i2);
                    if (z6) {
                        long jLongValue2 = number2 != null ? number2.longValue() : threadKey2.A13();
                        19I.A0H(k3e.A02);
                        B6W.A0E(k3e.A00, jLongValue2, false);
                    }
                }
                break;
            default:
                EsQ esQ = (EsQ) obj;
                csz.A0n(esQ);
                if (this.A06) {
                    esQ.A01(XYn.A01(new Fmg((Context) this.A00, (Djf) this.A04, (MutableState) this.A01, (EzY) this.A02, (Function1) this.A03), -2035855688));
                }
                break;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0602Klt(Context context, Djf djf, MutableState mutableState, EzY ezY, Function1 function1, boolean z) {
        super(1);
        this.$t = 3;
        this.A06 = z;
        this.A02 = ezY;
        this.A05 = null;
        this.A03 = function1;
        this.A04 = djf;
        this.A00 = context;
        this.A01 = mutableState;
    }
}
