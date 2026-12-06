package X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.marketplace.smartreply.v2.MarketplaceAutoReplyV2BottomSheet;
import java.util.Set;

/* JADX INFO: renamed from: X.Mpv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ViewOnClickListenerC5440Mpv implements View.OnClickListener {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final String A02;

    public ViewOnClickListenerC5440Mpv(Object obj, Object obj2, String str, int i) {
        this.$t = i;
        this.A01 = obj2;
        this.A02 = str;
        this.A00 = obj;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:33:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:35:0x00fa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:37:0x0100  */
    /* JADX WARN: Code duplicated, block: B:39:0x010b  */
    /* JADX WARN: Code duplicated, block: B:40:0x0110 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0112  */
    /* JADX WARN: Code duplicated, block: B:42:0x0117  */
    /* JADX WARN: Code duplicated, block: B:44:0x0122  */
    /* JADX WARN: Code duplicated, block: B:48:0x0136  */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws 0S4 {
        int iA05;
        String str;
        Context contextRequireContext;
        1js r0;
        View view2;
        CoC coC;
        int i;
        View viewFindViewById;
        boolean zIsEmpty;
        Context context;
        Resources resources;
        int i2;
        Context context2;
        Intent launchIntentForPackage;
        switch (this.$t) {
            case 0:
                iA05 = 05s.A05(-199213406);
                MarketplaceAutoReplyV2BottomSheet.A05((MarketplaceAutoReplyV2BottomSheet) this.A01, this.A02, true);
                WlN.A01((View) this.A00, 2132027837, -1).A06();
                i = 1754154912;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                iA05 = 05s.A05(345678589);
                LFP lfp = (LFP) this.A01;
                Set set = lfp.A0B;
                String str2 = this.A02;
                boolean zContains = set.contains(str2);
                TextView textView = (TextView) this.A00;
                if (zContains) {
                    set.remove(str2);
                    Context context3 = lfp.A01;
                    str = "darkTheme";
                    if (context3 != null) {
                        Resources resources2 = context3.getResources();
                        Context context4 = lfp.A01;
                        if (context4 != null) {
                            textView.setBackground(resources2.getDrawable(2132542602, context4.getTheme()));
                            contextRequireContext = lfp.requireContext();
                            r0 = 1js.A09;
                            textView.setTextColor(Fv3.A01(contextRequireContext, r0));
                            view2 = lfp.A02;
                            if (view2 != null) {
                                viewFindViewById = view2.findViewById(2131431711);
                                zIsEmpty = set.isEmpty();
                                context = lfp.A01;
                                if (zIsEmpty) {
                                    if (context == null) {
                                        csz.A0x(str);
                                    } else {
                                        resources = context.getResources();
                                        i2 = 2132542823;
                                        context2 = lfp.A01;
                                        if (context2 == null) {
                                            csz.A0x(str);
                                        }
                                        viewFindViewById.setBackground(resources.getDrawable(i2, context2.getTheme()));
                                    }
                                } else if (context == null) {
                                    csz.A0x(str);
                                } else {
                                    resources = context.getResources();
                                    i2 = 2132542824;
                                    context2 = lfp.A01;
                                    if (context2 == null) {
                                        csz.A0x(str);
                                    }
                                    viewFindViewById.setBackground(resources.getDrawable(i2, context2.getTheme()));
                                }
                            }
                            coC = lfp.A04;
                            if (coC != null) {
                                BOX.A06(coC.A00, "survey_timeout", 300000L);
                            }
                            i = -732755451;
                        } else {
                            csz.A0x("darkTheme");
                        }
                    } else {
                        csz.A0x("darkTheme");
                    }
                    break;
                } else {
                    set.add(str2);
                    Context context5 = lfp.A01;
                    str = "darkTheme";
                    if (context5 != null) {
                        Resources resources3 = context5.getResources();
                        Context context6 = lfp.A01;
                        if (context6 != null) {
                            textView.setBackground(resources3.getDrawable(2132542857, context6.getTheme()));
                            contextRequireContext = lfp.requireContext();
                            r0 = 1js.A06;
                            textView.setTextColor(Fv3.A01(contextRequireContext, r0));
                            view2 = lfp.A02;
                            if (view2 != null) {
                                viewFindViewById = view2.findViewById(2131431711);
                                zIsEmpty = set.isEmpty();
                                context = lfp.A01;
                                if (zIsEmpty) {
                                    if (context == null) {
                                        csz.A0x(str);
                                    } else {
                                        resources = context.getResources();
                                        i2 = 2132542823;
                                        context2 = lfp.A01;
                                        if (context2 == null) {
                                            csz.A0x(str);
                                        }
                                        viewFindViewById.setBackground(resources.getDrawable(i2, context2.getTheme()));
                                    }
                                } else if (context == null) {
                                    csz.A0x(str);
                                } else {
                                    resources = context.getResources();
                                    i2 = 2132542824;
                                    context2 = lfp.A01;
                                    if (context2 == null) {
                                        csz.A0x(str);
                                    }
                                    viewFindViewById.setBackground(resources.getDrawable(i2, context2.getTheme()));
                                }
                            }
                            coC = lfp.A04;
                            if (coC != null) {
                                BOX.A06(coC.A00, "survey_timeout", 300000L);
                            }
                            i = -732755451;
                        } else {
                            csz.A0x("darkTheme");
                        }
                    } else {
                        csz.A0x("darkTheme");
                    }
                    break;
                }
                throw 0S4.createAndThrow();
            default:
                iA05 = 05s.A05(1014631698);
                ((Rnr) 19I.A0F(((LE2) this.A01).A01)).A03(MDA.MCOM_ATTACH_RECEIPTS_TIER_2_FUNNEL, "app_opened");
                String str3 = this.A02;
                Context contextA08 = 18l.A08(((LEX) this.A00).A04);
                PackageManager packageManager = contextA08.getPackageManager();
                if (packageManager != null && (launchIntentForPackage = packageManager.getLaunchIntentForPackage(str3)) != null) {
                    0e7.A0A(contextA08, launchIntentForPackage);
                }
                i = -1545235594;
                break;
        }
        05s.A0B(i, iA05);
    }
}
