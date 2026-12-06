package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxNullable;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mvj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5799Mvj implements MailboxCallback {
    public final int $t;
    public final Object A00;
    public final Object A01;

    public C5799Mvj(Object obj, Object obj2, int i) {
        this.$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        String str;
        String str2;
        switch (this.$t) {
            case 0:
                Object obj2 = ((MailboxNullable) obj).value;
                if (obj2 != null) {
                    5jS r6 = (5jS) this.A00;
                    JTn jTn = (JTn) this.A01;
                    ArrayList arrayListA0z = 001.A0z();
                    for (Object obj3 : (AbstractCollection) obj2) {
                        if (obj3 instanceof HashMap) {
                            java.util.Map map = (java.util.Map) obj3;
                            Number numberA0m = 18k.A0m("thread_type", map);
                            if (numberA0m != null) {
                                long jLongValue = numberA0m.longValue();
                                String strA0h = 001.A0h("thread_key", map);
                                String strA0h2 = 001.A0h("thread_join_key", map);
                                ThreadKey threadKeyA01 = 2hN.A01(strA0h != null ? 39F.A0A(strA0h) : null, (Long) null, strA0h2 != null ? 39F.A0A(strA0h2) : null, (int) jLongValue, Long.parseLong(jTn.A00.A02));
                                String str3 = (String) map.get("message_id");
                                if (str3 != null && (str = (String) map.get("thread_name")) != null && (str2 = (String) map.get("sender_name")) != null) {
                                    String strA0h3 = 001.A0h("sender_full_name", map);
                                    if (strA0h3 == null) {
                                        strA0h3 = "";
                                    }
                                    Number numberA0m2 = 18k.A0m(18j.A00(222), map);
                                    if (numberA0m2 != null) {
                                        long jLongValue2 = numberA0m2.longValue();
                                        String strA0h4 = 001.A0h(7Bq.A00(7), map);
                                        if (strA0h4 == null) {
                                            strA0h4 = "";
                                        }
                                        Long l = (Long) map.get("message_content_type");
                                        Long l2 = (Long) map.get(4HV.A00(75));
                                        Lc2 lc2 = new Lc2();
                                        lc2.A04 = str3;
                                        lc2.A08 = str;
                                        lc2.A06 = str2;
                                        lc2.A05 = strA0h3;
                                        lc2.A00 = jLongValue2;
                                        lc2.A07 = strA0h4;
                                        lc2.A01 = threadKeyA01;
                                        lc2.A03 = l;
                                        lc2.A02 = l2;
                                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        arrayListA0z.add(lc2);
                                    }
                                }
                            }
                        }
                    }
                    r6.G1D(arrayListA0z);
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                if (18m.A1Z((AtomicBoolean) this.A00)) {
                    4HW.A1R(this.A01);
                }
                break;
            default:
                if (18m.A1Z((AtomicBoolean) this.A00)) {
                    ANR.A1M(this.A01, obj);
                }
                break;
        }
    }
}
