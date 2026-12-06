package X;

import android.content.Context;
import android.content.Intent;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.data.viewdata.threadsettings.groupmembers.GroupMembersViewData;
import com.facebook.messaging.messengerkids.plugins.core.mesettings.MessengerKidsProfileSetting;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.notify.plugins.mutexapp.threadsettingsdata.ThreadSettingsMuteData;
import com.facebook.messaging.wellbeing.selfremediation.block.plugins.core.groupmemberdata.ThreadSummaryGroupMemberDataProviderImplementation;
import com.facebook.messaging.wellbeing.selfremediation.block.user.BlockUserPersistingState;
import com.facebook.messaging.wellbeing.selfremediation.restrict.plugins.threadsettingsdata.RestrictThreadSettingsData;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.KVs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0218KVs implements 0Iw {
    public final int $t;
    public final Object A00;

    @NeverInline
    public C0218KVs(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    public static 1Fk A00(1Fj r2, Object obj, int i) {
        r2.A05(new C0218KVs(obj, i), "com.facebook.orca.users.ACTION_USERS_UPDATED");
        return r2.A02();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:67:0x01b8  */
    public final void EzR(Context context, Intent intent, 0Md r15) throws 0S4 {
        int iA00;
        int i;
        Long l;
        JhJ jhJ;
        JlN jlN;
        switch (this.$t) {
            case 0:
                iA00 = 18l.A05(intent, 132575113);
                ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("updated_users");
                if (parcelableArrayListExtra == null || parcelableArrayListExtra.isEmpty()) {
                    i = 1339628699;
                } else {
                    Iterator itA12 = 18k.A12(parcelableArrayListExtra);
                    while (itA12.hasNext()) {
                        Object next = itA12.next();
                        JSo jSo = (JSo) this.A00;
                        if (csz.areEqual(next, jSo.A08.A0p)) {
                            Jh3 jh3 = jSo.A05;
                            if (jh3 != null) {
                                jh3.A00.A1q();
                            }
                            i = 338619271;
                            break;
                        }
                    }
                    i = 338619271;
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                iA00 = 0BS.A00(1041795821);
                csz.A0q(intent, 1);
                ArrayList parcelableArrayListExtra2 = intent.getParcelableArrayListExtra("updated_users");
                if (parcelableArrayListExtra2 != null) {
                    JQ8 jq8 = (JQ8) this.A00;
                    if (parcelableArrayListExtra2.contains(jq8.A03)) {
                        HtO htO = jq8.A02.A00;
                        HtO.A00(htO.A01, htO);
                    }
                }
                i = -468544076;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                iA00 = 0BS.A00(-1499861580);
                csz.A0q(intent, 1);
                I1K i1k = (I1K) this.A00;
                ImmutableList immutableList = I1K.A0g;
                ArrayList parcelableArrayListExtra3 = intent.getParcelableArrayListExtra(18j.A00(39));
                if (parcelableArrayListExtra3 != null) {
                    GroupMembersViewData groupMembersViewData = i1k.A08;
                    if (groupMembersViewData == null) {
                        csz.A0x("groupMembersViewData");
                        throw 0S4.createAndThrow();
                    }
                    if (parcelableArrayListExtra3.contains(groupMembersViewData.A04()) && (jlN = i1k.A09) != null) {
                        jlN.A02.A06.FBj();
                    }
                }
                i = -1988338106;
                break;
            case 3:
                iA00 = 18l.A05(intent, 778059315);
                I1J i1j = (I1J) this.A00;
                ArrayList parcelableArrayListExtra4 = intent.getParcelableArrayListExtra(18j.A00(39));
                if (i1j.A09 != null && parcelableArrayListExtra4 != null && parcelableArrayListExtra4.contains(i1j.A0C) && (jhJ = i1j.A09) != null) {
                    jhJ.A00.A02.FBj();
                }
                i = 425592757;
                break;
            case 4:
                iA00 = 0BS.A00(1207235563);
                csz.A0n(context);
                int dimensionPixelSize = context.getResources().getDimensionPixelSize(2132410394);
                if (dimensionPixelSize > 0) {
                    FbUserSession fbUserSession = ((MessengerKidsProfileSetting) this.A00).A02;
                    6De r2 = (6De) 1DJ.A06(fbUserSession, 149280);
                    Integer num = 0Rv.A00;
                    JOj jOj = new JOj();
                    jOj.A02 = num;
                    jOj.A00 = dimensionPixelSize;
                    jOj.A01 = dimensionPixelSize;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    r2.FwF(fbUserSession, jOj);
                }
                i = 117215442;
                break;
            case 5:
                iA00 = 0BS.A00(2025793362);
                ((J3V) this.A00).A1s(true);
                i = 139583898;
                break;
            case 6:
                iA00 = 0BS.A00(-1019576186);
                ThreadSettingsMuteData.A00((ThreadSettingsMuteData) this.A00);
                i = -431964419;
                break;
            case 7:
                iA00 = 0BS.A00(2056499146);
                ThreadSummaryGroupMemberDataProviderImplementation.A00((ThreadSummaryGroupMemberDataProviderImplementation) this.A00);
                i = -1139849702;
                break;
            case 8:
                iA00 = 18l.A05(intent, 1657700928);
                ArrayList parcelableArrayListExtra5 = intent.getParcelableArrayListExtra("updated_users");
                if (parcelableArrayListExtra5 != null) {
                    K6N k6n = (K6N) this.A00;
                    BlockUserPersistingState blockUserPersistingState = k6n.A0M;
                    if (blockUserPersistingState == null) {
                        csz.A0x("state");
                        throw 0S4.createAndThrow();
                    }
                    if (!parcelableArrayListExtra5.contains(blockUserPersistingState.A04)) {
                        i = 606510661;
                    } else {
                        K6N.A0B(k6n, (ImmutableMap) null);
                        i = 91012471;
                    }
                } else {
                    i = 606510661;
                }
                break;
            case 9:
                iA00 = 18l.A05(intent, 2090595021);
                if (intent.getParcelableArrayListExtra("updated_users") != null) {
                    KCM.A01((KCM) this.A00);
                }
                i = -2002014175;
                break;
            case 10:
                iA00 = 18l.A05(intent, -1817873776);
                Jso jso = (Jso) this.A00;
                if (000.A00(17).equals(intent.getAction())) {
                    long longExtra = intent.getLongExtra("status_user_id", 0L);
                    boolean booleanExtra = intent.getBooleanExtra(000.A00(94), false);
                    boolean booleanExtra2 = intent.getBooleanExtra("status_in_progress", false);
                    boolean booleanExtra3 = intent.getBooleanExtra("status_success", false);
                    if (!booleanExtra2 && booleanExtra && (l = jso.A00) != null && longExtra == l.longValue()) {
                        if (jso.A01) {
                            jso.A05.G1u();
                            jso.A01 = false;
                        }
                        jso.A00 = null;
                        if (booleanExtra3) {
                            0YG r7 = jso.A03;
                            if (!r7.A1W()) {
                                K1p k1p = jso.A06;
                                FbUserSession fbUserSession2 = jso.A04;
                                ThreadSummary threadSummary = jso.A07;
                                k1p.A02(r7, fbUserSession2, 18k.A0S(threadSummary), threadSummary, AOv.A0O);
                            }
                        }
                    }
                }
                i = -976371901;
                break;
            case 11:
                iA00 = 0BS.A00(-310850467);
                RestrictThreadSettingsData restrictThreadSettingsData = (RestrictThreadSettingsData) this.A00;
                restrictThreadSettingsData.A04.A01(RestrictThreadSettingsData.A00(restrictThreadSettingsData), (String) null);
                i = -954663579;
                break;
            default:
                iA00 = 18l.A05(intent, 963937015);
                if (intent.getParcelableArrayListExtra("updated_users") != null) {
                    JzZ.A01((JzZ) this.A00);
                }
                i = -1681546370;
                break;
        }
        0BS.A01(i, iA00);
    }
}
