package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.communitymessaging.plugins.channellist.foldersubheader.CommunityMessagingFolderSubheaderImplementation;
import com.facebook.messaging.nativepagereply.plugins.filters.filtersegmentedcontrolitemsupplier.FilterSegmentedControlItemSupplierImplementation;
import com.facebook.messaging.navigation.plugins.drawerfoldersections.fbshortcutsfoldersection.FacebookShortcutsFolderSection;
import com.facebook.messaging.navigation.plugins.drawerfoldersections.subscriptionsfoldersection.SubscriptionsFolderSection;
import com.facebook.messaging.settings.plugins.iadrawer.drawerheader.MeSettingsDrawerHeaderImplementation;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.quickpromotion.debug.SeguePreviewSettingsActivity;
import com.facebook.zero.messenger.plugins.messenger.threadviewprefsdata.ThreadViewPrefsData;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.Set;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KVY implements 5yh, 5iC {
    public final int $t;
    public final Object A00;

    @NeverInline
    public KVY(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    public void onSharedPreferenceChanged(FbSharedPreferences fbSharedPreferences, 1Dh r12) {
        Yoq yoq;
        IqP iqPValueOf;
        InterfaceC0677Knq interfaceC0677Knq;
        switch (this.$t) {
            case 0:
                Qum.A0A((Qum) this.A00);
                return;
            case TonePalette.NEUTRAL /* 1 */:
                Hu6.A00((Hu6) this.A00);
                return;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                interfaceC0677Knq = (InterfaceC0677Knq) this.A00;
                interfaceC0677Knq.G4Y();
                return;
            case 3:
                csz.A0o(r12);
                if (r12.equals(JzE.A03)) {
                    Set setKeySet = ((JzE) this.A00).A01.keySet();
                    csz.A0a(setKeySet);
                    Iterator it = setKeySet.iterator();
                    while (it.hasNext()) {
                        Jsw jsw = ((JgJ) it.next()).A00;
                        jsw.A00 = null;
                        jsw.A0A.G4Y();
                    }
                    return;
                }
                return;
            case 4:
                csz.A0q(fbSharedPreferences, 0);
                CommunityMessagingFolderSubheaderImplementation communityMessagingFolderSubheaderImplementation = (CommunityMessagingFolderSubheaderImplementation) this.A00;
                if (fbSharedPreferences.BA7(communityMessagingFolderSubheaderImplementation.A08, false)) {
                    return;
                }
                1oU.A0F(communityMessagingFolderSubheaderImplementation.A05.A00, true);
                return;
            case 5:
                I1K.A04((I1K) this.A00);
                return;
            case 6:
            case 7:
            default:
                4HW.A1R(this.A00);
                return;
            case 8:
                FilterSegmentedControlItemSupplierImplementation filterSegmentedControlItemSupplierImplementation = (FilterSegmentedControlItemSupplierImplementation) this.A00;
                if (((3kJ) 19I.A0F(filterSegmentedControlItemSupplierImplementation.A04)).A00()) {
                    filterSegmentedControlItemSupplierImplementation.A05.A00(18j.A00(1247), 18j.A00(1387));
                    return;
                }
                return;
            case 9:
                GdZ gdZ = (GdZ) this.A00;
                gdZ.A0F(new 1vG("RED_WITH_TEXT", gdZ.A0G(), 0Rv.A0Y));
                return;
            case 10:
                FacebookShortcutsFolderSection facebookShortcutsFolderSection = (FacebookShortcutsFolderSection) this.A00;
                facebookShortcutsFolderSection.A00 = FacebookShortcutsFolderSection.A00(facebookShortcutsFolderSection);
                facebookShortcutsFolderSection.A07.EKg();
                return;
            case 11:
                SubscriptionsFolderSection subscriptionsFolderSection = (SubscriptionsFolderSection) this.A00;
                Kf6.A02(subscriptionsFolderSection, (5zU) subscriptionsFolderSection.A00.invoke(), 0);
                return;
            case 12:
                ((I0p) this.A00).A1q();
                return;
            case 13:
                K1i k1i = (K1i) this.A00;
                yoq = k1i.A09;
                IqP iqP = (IqP) yoq.getValue();
                if (iqP != null) {
                    boolean zContains = 18r.A0O(new 7Yp[]{7Yp.A05, 7Yp.A02}).contains(((7Yk) 19I.A0F(k1i.A04)).A03());
                    K1N k1n = (K1N) 19I.A0F(k1i.A02);
                    long jA06 = 18m.A06(19I.A0C(k1n.A00), 1Dn.A02(K1N.A02, k1i.A00.A00));
                    boolean z = iqP.A05;
                    int i = iqP.A02;
                    boolean z2 = iqP.A04;
                    int i2 = iqP.A01;
                    int i3 = iqP.A00;
                    iqPValueOf = new IqP();
                    iqPValueOf.A05 = z;
                    iqPValueOf.A02 = i;
                    iqPValueOf.A04 = z2;
                    iqPValueOf.A06 = zContains;
                    iqPValueOf.A01 = i2;
                    iqPValueOf.A03 = jA06;
                    iqPValueOf.A00 = i3;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    yoq.G16(iqPValueOf);
                    return;
                }
                return;
            case 14:
                JV9 jv9 = (JV9) this.A00;
                yoq = jv9.A08;
                iqPValueOf = Boolean.valueOf(((K0l) 19I.A0F(jv9.A02)).A01());
                yoq.G16(iqPValueOf);
                return;
            case 15:
                MeSettingsDrawerHeaderImplementation meSettingsDrawerHeaderImplementation = (MeSettingsDrawerHeaderImplementation) this.A00;
                meSettingsDrawerHeaderImplementation.A0C = Boolean.valueOf(19I.A0J(meSettingsDrawerHeaderImplementation.A06));
                HqA.A1K(meSettingsDrawerHeaderImplementation.A0B);
                return;
            case 16:
                I0F i0f = ((Jzb) this.A00).A08;
                if (i0f != null) {
                    i0f.A1j();
                    return;
                }
                return;
            case 17:
                interfaceC0677Knq = ((I1M) this.A00).A09;
                interfaceC0677Knq.G4Y();
                return;
            case 18:
                ((InterfaceC0703KoG) this.A00).Ekj();
                return;
            case 19:
                csz.A0o(r12);
                if (r12.equals(2GO.A0C)) {
                    SeguePreviewSettingsActivity.A00((SeguePreviewSettingsActivity) this.A00);
                    return;
                }
                return;
            case 20:
                QL5 ql5 = (QL5) this.A00;
                synchronized (ql5) {
                    HrR hrR = (HrR) 19I.A0F(ql5.A08);
                    FbSharedPreferences fbSharedPreferencesA0C = 19I.A0C(ql5.A0E);
                    if (fbSharedPreferencesA0C == null) {
                        throw 001.A0P();
                    }
                    ql5.A04 = HrR.valueOf(HrQ.A01(fbSharedPreferencesA0C, (HrS) 19I.A0F(ql5.A0G), hrR));
                }
                return;
            case 21:
                ThreadViewPrefsData.A00((ThreadViewPrefsData) this.A00);
                return;
        }
    }
}
