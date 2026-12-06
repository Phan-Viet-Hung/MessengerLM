package X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Klh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0590Klh extends Vuw implements Function1 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final String A06;
    public final String A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0590Klh(JGz jGz, ThreadKey threadKey, K63 k63, JGJ jgj, JG8 jg8, Long l, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.A01 = jgj;
        this.A06 = str;
        this.A05 = k63;
        this.A04 = threadKey;
        this.A02 = jg8;
        if (i != 0) {
            this.A07 = str2;
            this.A00 = l;
        } else {
            this.A00 = l;
            this.A07 = str2;
        }
        this.A03 = jGz;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        int i = this.$t;
        0dB r4 = (0dB) obj;
        HqD.A1D(r4, this.A01);
        if (i != 0) {
            r4.A0E("other_user_id", 18l.A0Z(this.A06));
            K63 k63 = (K63) this.A05;
            ThreadKey threadKey = (ThreadKey) this.A04;
            K63.A06(r4, threadKey, k63, this.A02);
            String str = this.A07;
            if (str == null) {
                str = "";
            }
            r4.A0F("request_id", str);
            r4.A0E("thread_id", Long.valueOf(18n.A05(Skh.A1S(K63.A05(threadKey, (Long) this.A00)))));
        } else {
            r4.A0F("other_user_id", this.A06);
            K63 k64 = (K63) this.A05;
            ThreadKey threadKey2 = (ThreadKey) this.A04;
            K63.A06(r4, threadKey2, k64, this.A02);
            r4.A0F("thread_id", K63.A05(threadKey2, (Long) this.A00));
            r4.A0F("request_id", this.A07);
        }
        r4.A0F("source_type", ((JGz) this.A03).name());
        return r4;
    }
}
