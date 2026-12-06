package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.messengerprefs.notif.NotifSettingsUpdateHandler;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.prefs.shared.FbSharedPreferences;

/* JADX INFO: renamed from: X.Kcw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0401Kcw implements Runnable {
    public static final String __redex_internal_original_name = "NotifSettingsUpdateHandler$updateSettings$1$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ 7Z8 A01;
    public final /* synthetic */ JRq A02;
    public final /* synthetic */ NotifSettingsUpdateHandler A03;
    public final /* synthetic */ JUr A04;
    public final /* synthetic */ JRr A05;
    public final /* synthetic */ MailboxNullable A06;

    public RunnableC0401Kcw(FbUserSession fbUserSession, 7Z8 r2, JRq jRq, NotifSettingsUpdateHandler notifSettingsUpdateHandler, JUr jUr, JRr jRr, MailboxNullable mailboxNullable) {
        this.A06 = mailboxNullable;
        this.A03 = notifSettingsUpdateHandler;
        this.A00 = fbUserSession;
        this.A04 = jUr;
        this.A05 = jRr;
        this.A01 = r2;
        this.A02 = jRq;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        boolean z2;
        J7i j7i = (J7i) this.A06.value;
        if (j7i != null) {
            NotifSettingsUpdateHandler notifSettingsUpdateHandler = this.A03;
            FbUserSession fbUserSession = this.A00;
            JUr jUr = this.A04;
            JRr jRr = this.A05;
            7Z8 r8 = this.A01;
            JRq jRq = this.A02;
            19I.A0H(notifSettingsUpdateHandler.A01);
            7Z9 r9 = (7Z9) 19I.A0F(notifSettingsUpdateHandler.A03);
            0MK r12 = r9.A01.A00;
            if ((((1rb) r12.get()).A06(fbUserSession) || 18k.A1Y(18l.A0L(r12), 72343956687633232L)) && r9.A00() != (z = ((6BW) j7i).resultSet.getBoolean(0, 4))) {
                r12.get();
                if (!1rb.A01(fbUserSession)) {
                    18l.A1M(19I.A0B(r9.A00), 1FI.A3R, z);
                }
            }
            19I.A0H(jUr.A04);
            boolean z3 = ((6BW) j7i).resultSet.getBoolean(0, 25);
            FbSharedPreferences fbSharedPreferencesA0C = 19I.A0C(jUr.A01);
            1Dh r1 = 1FI.A3J;
            if (z3 != fbSharedPreferencesA0C.BA7(r1, true)) {
                19I.A0H(jUr.A02);
                if (!1rb.A01(jUr.A00)) {
                    HqE.A1A(jUr.A01.A00, r1, z3);
                }
            }
            1qo r2 = (1qo) 19I.A0F(jRr.A04);
            FbUserSession fbUserSession2 = jRr.A00;
            csz.A0n(fbUserSession2);
            if (r2.A0X(fbUserSession2)) {
                boolean z4 = ((6BW) j7i).resultSet.getBoolean(0, 33);
                FbSharedPreferences fbSharedPreferencesA0C2 = 19I.A0C(jRr.A01);
                1Dh r3 = 1FI.A3T;
                if (z4 != fbSharedPreferencesA0C2.BA7(r3, true)) {
                    19I.A0H(jRr.A02);
                    if (!1rb.A01(jRr.A00)) {
                        HqE.A1A(jRr.A01.A00, r3, z4);
                    }
                }
            }
            if (r8.A02() && (z2 = ((6BW) j7i).resultSet.getBoolean(0, 28)) != 7Z8.A01(r8)) {
                19I.A0H(r8.A02);
                if (!1rb.A01(r8.A00)) {
                    7Z8.A00(r8, z2);
                }
            }
            JtZ jtZ = (JtZ) 19I.A0F(notifSettingsUpdateHandler.A00);
            if (jtZ.A01(fbUserSession)) {
                19I.A0H(jtZ.A02);
                if (!1rb.A01(fbUserSession)) {
                    boolean z5 = ((6BW) j7i).resultSet.getBoolean(0, 22);
                    0MK r10 = jtZ.A01.A00;
                    FbSharedPreferences fbSharedPreferencesA0b = 18k.A0b(r10);
                    1Dh r4 = 1FI.A3G;
                    if (fbSharedPreferencesA0b.BA7(r4, true) != z5) {
                        HqE.A1A(r10, r4, z5);
                    }
                    boolean z6 = ((6BW) j7i).resultSet.getBoolean(0, 18k.A1Y(1B2.A09(), 36317234137804576L) ? 31 : 23);
                    FbSharedPreferences fbSharedPreferencesA0b2 = 18k.A0b(r10);
                    1Dh r5 = 1FI.A31;
                    if (fbSharedPreferencesA0b2.BA7(r5, true) != z6) {
                        HqE.A1A(r10, r5, z6);
                    }
                    boolean z7 = ((6BW) j7i).resultSet.getBoolean(0, 27);
                    FbSharedPreferences fbSharedPreferencesA0b3 = 18k.A0b(r10);
                    1Dh r6 = 1FI.A33;
                    if (fbSharedPreferencesA0b3.BA7(r6, true) != z7) {
                        HqE.A1A(r10, r6, z7);
                    }
                    boolean z8 = ((6BW) j7i).resultSet.getBoolean(0, 30);
                    FbSharedPreferences fbSharedPreferencesA0b4 = 18k.A0b(r10);
                    1Dh r7 = 1FI.A2v;
                    if (fbSharedPreferencesA0b4.BA7(r7, true) != z8) {
                        HqE.A1A(r10, r7, z8);
                    }
                }
            }
            if (18k.A1Y(1B2.A06(), 72342337484761903L)) {
                boolean z9 = ((6BW) j7i).resultSet.getBoolean(0, 34);
                FbSharedPreferences fbSharedPreferencesA0C3 = 19I.A0C(jRq.A02);
                1Dh r11 = 1FI.A38;
                if (z9 != 18l.A1Y(fbSharedPreferencesA0C3, r11)) {
                    19I.A0H(jRq.A03);
                    if (!1rb.A01(jRq.A00)) {
                        HqE.A1A(jRq.A02.A00, r11, z9);
                    }
                }
            }
            Jsd jsd = (Jsd) 1DJ.A06(fbUserSession, 116117);
            19I.A0H(jsd.A04);
            FbUserSession fbUserSession3 = jsd.A01;
            if (1rb.A00(fbUserSession3) || ((1rb) 19I.A0F(jsd.A04)).A04(fbUserSession3)) {
                jsd.A07 = true;
                jsd.A00 = ((6BW) j7i).resultSet.getInteger(0, 17);
                Jsd.A00(jsd, j7i);
                19I.A0H(jsd.A06);
                int i = jsd.A00;
                0K2 r13 = 1Nf.A00(fbUserSession3).A5Z(18j.A00(890));
                String str = i == 1 ? "mib" : "messenger";
                if (r13.isSampled()) {
                    r13.A9w("event", "app_selector_client_synced");
                    r13.A9w("app_selected", str);
                    r13.EAs();
                }
            }
            JlR jlR = (JlR) 19I.A0F(notifSettingsUpdateHandler.A02);
            boolean z10 = ((6BW) j7i).resultSet.getBoolean(0, 32);
            0MK r14 = jlR.A00.A00;
            FbSharedPreferences fbSharedPreferencesA0b5 = 18k.A0b(r14);
            1Dh r15 = 1FI.A3I;
            if (fbSharedPreferencesA0b5.BA7(r15, true) != z10) {
                19I.A0H(jlR.A01);
                if (1rb.A01(fbUserSession)) {
                    return;
                }
                HqE.A1A(r14, r15, z10);
            }
        }
    }
}
