package X;

import android.content.Context;
import android.view.View;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.digest.ui.MetaAiDigestBottomsheetFragment;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.linkhandling.logger.model.DeepLinkLauncherSource;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* JADX INFO: renamed from: X.KQv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0093KQv implements Q9h {
    public final int $t;
    public final Object A00;
    public final boolean A01;

    public C0093KQv(int i, Object obj, boolean z) {
        this.$t = i;
        this.A00 = obj;
        this.A01 = z;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:44:0x00d0  */
    public final void onClick(View view) throws 0S4 {
        String str;
        switch (this.$t) {
            case 0:
                MetaAiDigestBottomsheetFragment metaAiDigestBottomsheetFragment = (MetaAiDigestBottomsheetFragment) this.A00;
                Gq9 gq9 = MigBottomSheetDialogFragment.A00;
                19I.A0H(metaAiDigestBottomsheetFragment.A00);
                FbUserSession fbUserSession = ((BaseMigBottomSheetDialogFragment) metaAiDigestBottomsheetFragment).fbUserSession;
                0V3 r1 = metaAiDigestBottomsheetFragment.A01;
                String str2 = ((Noe) r1.getValue()).A02;
                String str3 = ((Noe) r1.getValue()).A01;
                Long lA0Z = str3 != null ? 18l.A0Z(str3) : null;
                boolean z = this.A01;
                0K2 r2 = HqB.A06(fbUserSession).A5Z("meta_ai_digest_interactions");
                if (r2.isSampled()) {
                    String str4 = z ? "meta_ai_digest_see_more_on_fb_with_fb_app" : "meta_ai_digest_see_more_on_fb";
                    4HW.A1L(r2, "action_type", 0);
                    HqE.A10(7HZ.A01, r2, str4, str2);
                    Nrm nrm = new Nrm();
                    nrm.A06(Yor.A00(133), lA0Z);
                    r2.A9z(nrm, 4HV.A00(1647));
                    r2.EAs();
                }
                b8x b8xVar = (b8x) Fv3.A0v(metaAiDigestBottomsheetFragment, 165359);
                Context contextRequireContext = metaAiDigestBottomsheetFragment.requireContext();
                Qmm qmmA03 = Qmm.A03(4HW.A0G(Fv2.A00(302)));
                DeepLinkLauncherSource deepLinkLauncherSource = DeepLinkLauncherSource.A12;
                b6y b6yVar = new b6y();
                b6yVar.A06 = "MetaAiDigestBottomsheetFragment#updateContent:1";
                Fv4.A0t(contextRequireContext, b6yVar, b8xVar, deepLinkLauncherSource, qmmA03);
                metaAiDigestBottomsheetFragment.A1O();
                return;
            case TonePalette.NEUTRAL /* 1 */:
                boolean z2 = this.A01;
                IyJ iyJ = (IyJ) this.A00;
                JEz[] jEzArr = IyJ.A08;
                I15 i15 = iyJ.A01;
                if (z2) {
                    Vl9 vl9 = i15.A03;
                    if (vl9 != null) {
                        vl9.Ahr((75T) null, 0Rv.A0F);
                        return;
                    }
                    return;
                }
                18l.A1M(18m.A0K().edit(), 396.A07(1FI.A0e, String.valueOf(i15.A00)), true);
                Jpo jpo = (Jpo) 19I.A0F(i15.A09);
                FbUserSession fbUserSession2 = i15.A02;
                if (fbUserSession2 == null) {
                    18k.A1I();
                } else {
                    JEz jEz = ((Jqm) 19I.A0F(i15.A0A)).A00().A01;
                    String strValueOf = String.valueOf(i15.A00);
                    String str5 = i15.A04;
                    String str6 = i15.A05;
                    if (str6 == null) {
                        csz.A0x("parentSurface");
                    } else {
                        K3q k3qA0W = HqC.A0W(jpo.A00);
                        if (jEz == null) {
                            str = null;
                        } else {
                            int iOrdinal = jEz.ordinal();
                            if (iOrdinal == 1) {
                                str = "going_button";
                            } else if (iOrdinal == 4 || iOrdinal == 2) {
                                str = "maybe_button";
                            } else if (iOrdinal == 5 || iOrdinal == 3) {
                                str = "not_going_button";
                            } else {
                                str = null;
                            }
                        }
                        k3qA0W.A03(fbUserSession2, new CommunityMessagingLoggerModel("thread_view".equals(str6) ? JHL.A0h : "qp_banner".equals(str6) ? JHL.A0c : null, (2zL) null, str5, (String) null, (String) null, (String) null, str, "rsvp_sheet", "event_rsvp_sheet_respond", (String) null, (String) null, 39C.A03("event_id", strValueOf)));
                        JlE jlE = (JlE) 19I.A0F(i15.A0B);
                        long j = i15.A00;
                        long j2 = i15.A01;
                        FbUserSession fbUserSessionA0E = Fv8.A0E(i15);
                        csz.A0f(fbUserSessionA0E);
                        Jqm jqm = jlE.A00;
                        if (jqm != null) {
                            JEz jEz2 = jqm.A00().A01;
                            if (jEz2 != null) {
                                19I.A0H(jlE.A02);
                                Jqm jqm2 = jlE.A00;
                                if (jqm2 == null) {
                                    csz.A0x("uiModel");
                                } else {
                                    JEz jEz3 = jqm2.A00().A00;
                                    csz.A0g(jEz3);
                                    MailboxFeature mailboxFeature = (MailboxFeature) 1DJ.A06(fbUserSessionA0E, 65579);
                                    int i = jEz2.value;
                                    int i2 = jEz3.value;
                                    5He r5 = mailboxFeature.mMailboxApiHandleMetaProvider.Amp(0);
                                    MailboxFutureImpl mailboxFutureImplA03 = 390.A03(r5);
                                    18m.A15(mailboxFutureImplA03, r5, new C0141KSr(mailboxFeature, mailboxFutureImplA03, i, i2, 0, j, j2), false);
                                }
                                break;
                            }
                            Vl9 vl10 = i15.A03;
                            if (vl10 != null) {
                                vl10.Ahr((75T) null, 0Rv.A0D);
                                return;
                            }
                            return;
                        }
                        csz.A0x("uiModel");
                    }
                }
                break;
                break;
            default:
                J3W j3w = (J3W) this.A00;
                Context context = j3w.getContext();
                boolean zA02 = J3W.A02(j3w);
                if (J3W.A03(j3w)) {
                    j3w.A05 = Boolean.valueOf(j3w.A0C);
                    j3w.A06 = Boolean.valueOf(j3w.A0B);
                    j3w.A1s();
                    j3w.A1q();
                }
                if (!zA02 || j3w.A07 == null || context == null) {
                    return;
                }
                0MK r3 = j3w.A0N.A00;
                if (r3.get() == null) {
                    return;
                }
                b96 b96Var = (b96) r3.get();
                if (b96Var == null) {
                    throw 001.A0P();
                }
                FbUserSession fbUserSession3 = j3w.A02;
                if (fbUserSession3 != null) {
                    b96Var.A00(context, K8A.A00(j3w, 68), fbUserSession3, this.A01);
                    return;
                }
                18k.A1I();
                break;
                break;
        }
        throw 0S4.createAndThrow();
    }
}
