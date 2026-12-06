package X;

import android.content.Context;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.homebase.HomebaseNuxLauncher;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.user.model.UserKey;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Klu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0603Klu extends Vuw implements Function1 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final String A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0603Klu(JGz jGz, ThreadKey threadKey, K63 k63, JGJ jgj, JG8 jg8, Long l, String str, int i) {
        super(1);
        this.$t = i;
        this.A01 = jgj;
        if (2 - i != 0) {
            this.A06 = str;
            this.A05 = k63;
            this.A04 = threadKey;
            this.A02 = jg8;
        } else {
            this.A05 = k63;
            this.A04 = threadKey;
            this.A02 = jg8;
            this.A06 = str;
        }
        this.A00 = l;
        this.A03 = jGz;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        0dB r10;
        ThreadKey threadKey;
        String strA04;
        String str;
        switch (this.$t) {
            case 0:
                Function0 function0 = (Function0) obj;
                csz.A0n(function0);
                5LF r5 = (5LF) 19I.A0F(((HomebaseNuxLauncher) this.A05).A00);
                Context context = (Context) this.A00;
                FbUserSession fbUserSession = (FbUserSession) this.A02;
                0YG r2 = (0YG) this.A03;
                HqW hqWA02 = HqW.A02(function0, 41);
                ThreadKey threadKey2 = (ThreadKey) this.A04;
                7HZ r3 = (7HZ) this.A01;
                CaQ caQ = CaQ.A06;
                String str2 = this.A06;
                18m.A1A(context, fbUserSession, r2);
                csz.A0j(r3);
                csz.A0l(str2);
                5LF.A0D(context, r2, r3, fbUserSession, r5, threadKey2, caQ, (Integer) null, str2, function0, hqWA02);
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                boolean zA1V = 001.A1V(obj);
                if (18m.A1Z((AtomicBoolean) this.A02)) {
                    Nhc nhc = (Nhc) this.A05;
                    1Cz r0 = 19I.A06(nhc.A1b);
                    P3l p3l = (P3l) this.A03;
                    String str3 = this.A06;
                    r0.A05(new Puy((MontageCard) this.A00, p3l, nhc, (Nly) this.A01, (UserKey) this.A04, str3, zA1V));
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                r10 = (0dB) obj;
                HqD.A1D(r10, this.A01);
                K63 k63 = (K63) this.A05;
                threadKey = (ThreadKey) this.A04;
                K63.A06(r10, threadKey, k63, this.A02);
                strA04 = this.A06;
                str = "other_user_id";
                r10.A0F(str, strA04);
                r10.A0F("thread_id", K63.A05(threadKey, (Long) this.A00));
                r10.A0F("source_type", ((JGz) this.A03).name());
                return r10;
            case 3:
                r10 = (0dB) obj;
                HqD.A1D(r10, this.A01);
                r10.A0F("other_user_id", this.A06);
                K63 k64 = (K63) this.A05;
                threadKey = (ThreadKey) this.A04;
                strA04 = K63.A04(threadKey, k64, (JG8) this.A02);
                str = "source";
                r10.A0F(str, strA04);
                r10.A0F("thread_id", K63.A05(threadKey, (Long) this.A00));
                r10.A0F("source_type", ((JGz) this.A03).name());
                return r10;
            default:
                r10 = (0dB) obj;
                HqD.A1D(r10, this.A01);
                r10.A0E("other_user_id", 18l.A0Z(this.A06));
                K63 k65 = (K63) this.A05;
                ThreadKey threadKey3 = (ThreadKey) this.A04;
                K63.A06(r10, threadKey3, k65, this.A02);
                r10.A0E("thread_id", Long.valueOf(18n.A05(Skh.A1S(K63.A05(threadKey3, (Long) this.A00)))));
                r10.A0F("source_type", ((JGz) this.A03).name());
                return r10;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0603Klu(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, String str, int i) {
        super(1);
        this.$t = i;
        this.A05 = obj5;
        this.A00 = obj;
        this.A02 = obj4;
        this.A03 = obj2;
        this.A04 = obj6;
        this.A01 = obj3;
        this.A06 = str;
    }
}
