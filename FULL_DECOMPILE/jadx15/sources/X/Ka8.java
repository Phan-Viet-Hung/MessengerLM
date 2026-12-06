package X;

import com.facebook.litho.LithoView;
import com.facebook.messaging.communitymessaging.communityprofile.CommunityEditingProfileFragment;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Ka8 implements Runnable {
    public static final String __redex_internal_original_name = "CommunityEditingProfileFragment$saveCommunityProfileChange$1$1$1";
    public final /* synthetic */ CommunityEditingProfileFragment A00;
    public final /* synthetic */ IqN A01;

    public Ka8(CommunityEditingProfileFragment communityEditingProfileFragment, IqN iqN) {
        this.A00 = communityEditingProfileFragment;
        this.A01 = iqN;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:23:0x0074  */
    @Override // java.lang.Runnable
    public final void run() throws 0S4 {
        boolean z;
        CommunityEditingProfileFragment communityEditingProfileFragment = this.A00;
        7lk r3 = HqC.A0o(communityEditingProfileFragment.A0A);
        LithoView lithoView = communityEditingProfileFragment.A00;
        if (lithoView == null) {
            Fv3.A18();
        } else {
            MigColorScheme migColorScheme = communityEditingProfileFragment.A07;
            if (migColorScheme == null) {
                Fv3.A1B();
            } else {
                r3.A05(lithoView, migColorScheme, Fv4.A0m(communityEditingProfileFragment, 2132021331));
                CommunityEditingProfileFragment.A05(communityEditingProfileFragment);
                K0O k0o = communityEditingProfileFragment.A02;
                if (k0o == null) {
                    csz.A0x("communityProfileLogger");
                } else {
                    Community community = communityEditingProfileFragment.A03;
                    if (community == null) {
                        csz.A0x("community");
                    } else {
                        long jA09 = HqC.A09(community);
                        Community community2 = communityEditingProfileFragment.A03;
                        if (community2 != null) {
                            long jA0A = HqC.A0A(community2);
                            long jA03 = HqE.A03(communityEditingProfileFragment.A0C);
                            IqN iqN = this.A01;
                            String strValueOf = String.valueOf(iqN.A00);
                            String strValueOf2 = String.valueOf(iqN.A01);
                            String strValueOf3 = String.valueOf(iqN.A06);
                            String str = iqN.A02;
                            if (str != null) {
                                z = str.length() > 0;
                            }
                            K0O.A01(k0o, strValueOf, strValueOf2, strValueOf3, 4, jA09, jA0A, jA03, z);
                            return;
                        }
                        csz.A0x("community");
                    }
                }
            }
        }
        throw 0S4.createAndThrow();
    }
}
