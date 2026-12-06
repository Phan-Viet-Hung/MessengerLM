package com.facebook.messaging.marketplace.banner.messagingcommerce;

import X.000;
import X.001;
import X.05s;
import X.0Jy;
import X.0MK;
import X.0S4;
import X.18n;
import X.19H;
import X.19I;
import X.19h;
import X.1Rt;
import X.1uA;
import X.20X;
import X.393;
import X.6BK;
import X.7km;
import X.8zt;
import X.C3075LnD;
import X.C4606MWf;
import X.Fv4;
import X.Fv8;
import X.HqA;
import X.WtI;
import X.WtJ;
import X.XLX;
import X.csz;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.widget.dialog.SlidingSheetFullScreenDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.payments.p2m.logging.McomThreadIds;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MarkAsShippedShipmentDetailsFragment extends SlidingSheetFullScreenDialogFragment {
    public FbUserSession A00;
    public 7km A01;
    public 0Jy A02;
    public final 19I A04 = Fv4.A0J();
    public final 19I A03 = 19H.A00(131381);
    public final 19I A05 = 19h.A00(32895);

    public void onCreate(Bundle bundle) {
        int iA02 = 05s.A02(1706212732);
        super.onCreate(bundle);
        this.A00 = Fv8.A0E(this);
        this.A02 = 19h.A00(131089);
        05s.A08(-2022832030, iA02);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Throwable thA0Q;
        int i;
        int iA02 = 05s.A02(1474946152);
        csz.A0n(layoutInflater);
        Bundle bundle2 = ((Fragment) this).mArguments;
        if (bundle2 != null) {
            boolean zContainsKey = bundle2.containsKey("BUNDLE_KEY_CARRIERS");
            String strA00 = 000.A00(3);
            if (zContainsKey) {
                ArrayList parcelableArrayList = bundle2.getParcelableArrayList("BUNDLE_KEY_CARRIERS");
                if (parcelableArrayList == null) {
                    thA0Q = 001.A0Q("Required value was null.");
                    i = -68675140;
                } else if (!bundle2.containsKey("BUNDLE_KEY_MESSAGE_THREAD_ID")) {
                    thA0Q = 001.A0O(strA00);
                    i = 856736437;
                } else if (!bundle2.containsKey("BUNDLE_KEY_ATTACHED_INVOICE_ID")) {
                    thA0Q = 001.A0O(strA00);
                    i = -506892118;
                } else if (!bundle2.containsKey("BUNDLE_KEY_MESSAGE_THREAD_ID")) {
                    thA0Q = 001.A0O(strA00);
                    i = -930042558;
                } else if (!bundle2.containsKey("BUNDLE_KEY_SESSION_ID")) {
                    thA0Q = 001.A0O(strA00);
                    i = -2098008410;
                } else if (bundle2.containsKey("BUNDLE_KEY_SHOULD_UPDATE_THREAD_LABEL")) {
                    String string = bundle2.getString("BUNDLE_KEY_MESSAGE_THREAD_ID");
                    if (string != null) {
                        String string2 = bundle2.getString("BUNDLE_KEY_SESSION_ID");
                        if (string2 != null) {
                            String string3 = bundle2.getString("BUNDLE_KEY_BUYER_FIRST_NAME");
                            if (string3 != null) {
                                String string4 = bundle2.getString("BUNDLE_KEY_LISTING_INVENTORY_TYPE");
                                if (string4 != null) {
                                    int i2 = bundle2.getInt("BUNDLE_KEY_BUYER_ID");
                                    boolean z = bundle2.getBoolean("BUNDLE_KEY_SHOULD_UPDATE_THREAD_LABEL");
                                    McomThreadIds mcomThreadIds = new McomThreadIds(bundle2.getString("BUNDLE_KEY_ATTACHED_INVOICE_ID"), string4, "", i2, string, null, string2);
                                    XLX xlx = (XLX) 19I.A0F(this.A03);
                                    FbUserSession fbUserSession = this.A00;
                                    if (fbUserSession != null) {
                                        xlx.A00(fbUserSession, WtJ.A04, WtI.A04, mcomThreadIds, (ImmutableMap) null, "mas_open_shipment_details_input_screen");
                                        requireContext();
                                        Context contextRequireContext = requireContext();
                                        FbUserSession fbUserSession2 = this.A00;
                                        fbUserSession2.getClass();
                                        ImmutableList.Builder builder = ImmutableList.builder();
                                        builder.addAll(parcelableArrayList);
                                        ImmutableList immutableListA00 = 393.A00(builder);
                                        0MK r6 = this.A04.A00;
                                        MigColorScheme migColorSchemeA0V = HqA.A0V(r6);
                                        C4606MWf c4606MWf = new C4606MWf(this);
                                        20X r5 = 1Rt.A02;
                                        csz.A0j(migColorSchemeA0V);
                                        C3075LnD c3075LnD = new C3075LnD();
                                        c3075LnD.A00 = fbUserSession2;
                                        c3075LnD.A05 = immutableListA00;
                                        c3075LnD.A02 = c4606MWf;
                                        c3075LnD.A04 = mcomThreadIds;
                                        c3075LnD.A06 = string3;
                                        c3075LnD.A07 = z;
                                        c3075LnD.A03 = migColorSchemeA0V;
                                        c3075LnD.A01 = r5;
                                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        LithoView lithoViewA00 = 1uA.A00(contextRequireContext, c3075LnD);
                                        18n.A0s(lithoViewA00, HqA.A0V(r6));
                                        Dialog dialogA1B = A1B();
                                        if (dialogA1B != null && dialogA1B.getWindow() != null) {
                                            0Jy r0 = this.A02;
                                            if (r0 == null) {
                                                csz.A0x("migSystemBarUiHelper");
                                                throw 0S4.createAndThrow();
                                            }
                                            8zt r4 = (8zt) r0.get();
                                            Dialog dialogA1B2 = A1B();
                                            csz.A0p(dialogA1B2);
                                            Window window = dialogA1B2.getWindow();
                                            csz.A0p(window);
                                            r4.A03(window, HqA.A0V(r6));
                                        }
                                        7km r1 = ((6BK) 19I.A0F(this.A05)).A00(requireContext());
                                        this.A01 = r1;
                                        r1.A02();
                                        05s.A08(-1466861756, iA02);
                                        return lithoViewA00;
                                    }
                                    thA0Q = 001.A0Q("Required value was null.");
                                    i = 851254270;
                                } else {
                                    thA0Q = 001.A0Q("Required value was null.");
                                    i = 711376586;
                                }
                            } else {
                                thA0Q = 001.A0Q("Required value was null.");
                                i = 1255040620;
                            }
                        } else {
                            thA0Q = 001.A0Q("Required value was null.");
                            i = 1545004223;
                        }
                    } else {
                        thA0Q = 001.A0Q("Required value was null.");
                        i = -36270429;
                    }
                } else {
                    thA0Q = 001.A0O(strA00);
                    i = 299225664;
                }
            } else {
                thA0Q = 001.A0O(strA00);
                i = 1482695124;
            }
        } else {
            thA0Q = 001.A0Q("Required value was null.");
            i = -1782307342;
        }
        05s.A08(i, iA02);
        throw thA0Q;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void onDestroy() throws 0S4 {
        int iA02 = 05s.A02(813236);
        super/*X.551*/.onDestroy();
        7km r0 = this.A01;
        if (r0 == null) {
            csz.A0x("viewOrientationLockHelper");
            throw 0S4.createAndThrow();
        }
        r0.A03();
        05s.A08(-1083659657, iA02);
    }
}
