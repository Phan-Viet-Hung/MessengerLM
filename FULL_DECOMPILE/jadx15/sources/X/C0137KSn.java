package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.community.mca.MailboxCommunityJNI;
import com.facebook.messaging.messengerprefs.notif.NotifSettingsUpdateHandler;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.simplejni.NativeHolder;
import dalvik.annotation.optimization.NeverInline;
import java.util.Set;

/* JADX INFO: renamed from: X.KSn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0137KSn implements MailboxCallback {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;

    @NeverInline
    public C0137KSn(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        this.$t = i;
        this.A05 = obj4;
        this.A00 = obj;
        this.A04 = obj6;
        this.A01 = obj2;
        this.A03 = obj5;
        this.A02 = obj3;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        switch (this.$t) {
            case 0:
                Object obj2 = this.A02;
                Object obj3 = this.A05;
                6Df r4 = (6Df) this.A04;
                Fv4.A1X(r4, (NativeHolder) MailboxCommunityJNI.dispatchOOOOO(10, obj, obj2, obj3, new Hr9(6, this, this.A01, r4)), this.A03);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                csz.A0n(mailboxNullable);
                NotifSettingsUpdateHandler notifSettingsUpdateHandler = (NotifSettingsUpdateHandler) this.A05;
                19I.A0G(notifSettingsUpdateHandler.A04).execute(new RunnableC0401Kcw((FbUserSession) this.A02, (7Z8) this.A00, (JRq) this.A01, notifSettingsUpdateHandler, (JUr) this.A03, (JRr) this.A04, mailboxNullable));
                break;
            default:
                22S r13 = (22S) this.A05;
                6BW r5 = (6BW) ((MailboxNullable) obj).value;
                Number number = (Number) this.A04;
                long jLongValue = number.longValue();
                3XB r11 = (3XB) this.A01;
                Gjj gjj = (Gjj) this.A03;
                FbUserSession fbUserSession = r13.A01;
                JmF jmF = (JmF) this.A02;
                if (r5 != null && 18k.A04(r5) != 0) {
                    if (jmF != null) {
                        jmF.A00++;
                        jmF.A01 = true;
                    }
                    Long nullableLong = r5.resultSet.getNullableLong(0, 0);
                    if (nullableLong != null) {
                        long jLongValue2 = nullableLong.longValue();
                        long jA01 = HqC.A01(r5, 0);
                        for (4So r10 : 4So.values()) {
                            if (r10.mValue == jA01) {
                                int integer = r5.resultSet.getInteger(0, 3);
                                22S.A00(r10, r11, fbUserSession, r13, gjj, 6BW.A00(r5, 0), integer, integer == 4096 ? jLongValue : jLongValue2, jLongValue, jLongValue2);
                            }
                        }
                    }
                    break;
                } else {
                    Set set = r13.A02;
                    set.remove(number);
                    if (jmF != null) {
                        jmF.A00++;
                    }
                    19I r7 = 1DJ.A01(fbUserSession, 98851);
                    if (jmF != null) {
                        Long l = jmF.A03;
                        if (jmF.A00 == jmF.A02 && !jmF.A01 && !set.contains(l)) {
                            19I.A0H(r7);
                            long jLongValue3 = l.longValue();
                            set.add(l);
                            set.remove(Long.valueOf(jLongValue3));
                            break;
                        }
                    }
                }
                break;
        }
    }
}
