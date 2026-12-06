package X;

import android.app.Activity;
import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.util.LruCache;
import android.view.View;
import android.view.animation.TranslateAnimation;
import android.widget.TextView;
import android.widget.ViewFlipper;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.LithoView;
import com.facebook.messaging.aibot.nux.MetaAIVoiceNuxFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.xma.topicsubscription.TopicSubscriptionDigestBottomSheet;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.payments.p2m.attachreceipt.AttachReceiptActivity;
import com.facebook.payments.p2m.attachreceipt.models.BankAccountDetail;
import com.facebook.payments.p2m.attachreceipt.photopicker.AttachReceiptPhotoPickerActivity;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import com.facebook.widget.text.BetterTextView;
import com.facebook.xapp.messaging.composer.collapse.event.DeactivatePluginsAndSoftInputEvent;
import com.google.common.collect.ImmutableSet;
import com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Mpy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ViewOnClickListenerC5443Mpy implements View.OnClickListener {
    public final int $t;
    public final Object A00;

    public ViewOnClickListenerC5443Mpy(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    public static void A00(View view, Object obj, int i) {
        view.setOnClickListener(new ViewOnClickListenerC5443Mpy(obj, i));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:175:0x05be  */
    /* JADX WARN: Code duplicated, block: B:177:0x05c2  */
    /* JADX WARN: Code duplicated, block: B:182:0x05d4  */
    /* JADX WARN: Code duplicated, block: B:184:0x05d8  */
    /* JADX WARN: Code duplicated, block: B:236:0x05cd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v26, types: [android.view.View, com.facebook.payments.p2m.attachreceipt.ui.AttachReceiptCopyButtonView] */
    /* JADX WARN: Type inference failed for: r3v11, types: [android.app.Activity, android.content.Context, com.facebook.payments.p2m.attachreceipt.AttachReceiptActivity] */
    /* JADX WARN: Type inference failed for: r3v9, types: [android.app.Activity, com.facebook.base.activity.FbFragmentActivity, com.facebook.payments.p2m.attachreceipt.photopicker.AttachReceiptPhotoPickerActivity] */
    /* JADX WARN: Type inference failed for: r6v2, types: [android.view.View, com.facebook.payments.p2m.attachreceipt.ui.AttachReceiptCopyButtonView] */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws 0S4 {
        int iA05;
        int i;
        C5248MkY c5248MkY;
        Xew xewA00;
        YZ2 yz2;
        boolean zA03;
        C5248MkY c5248MkY2;
        WgL wgL;
        WgL wgL2;
        L9E l9e;
        switch (this.$t) {
            case 0:
                iA05 = 05s.A05(864100818);
                L9D l9d = (L9D) this.A00;
                l9d.A04.onCancel();
                l9d.A02.post(new RunnableC6239N7s(l9d));
                i = 771978553;
                05s.A0B(i, iA05);
                return;
            case TonePalette.NEUTRAL /* 1 */:
                iA05 = 05s.A05(-1898890083);
                L9D l9d2 = (L9D) this.A00;
                l9d2.A02.post(new RunnableC6239N7s(l9d2));
                L9B l9b = (L9B) l9d2.A03;
                switch (l9b.$t) {
                    case 0:
                        SyH syH = (SyH) l9b.A00;
                        Syo syo = (Syo) syH.A0O.peek();
                        if (syo != null) {
                            syo.A03.FRP();
                            if (syH.A0F) {
                                SyK syK = syH.A03;
                                if (syK != null && (l9e = syH.A06) != null) {
                                    l9e.A02.post(new RunnableC1659L9a(syK, l9e));
                                }
                            } else {
                                QNj.A00(new SzI(syH, 0));
                            }
                        }
                        break;
                    case TonePalette.NEUTRAL /* 1 */:
                        ((Runnable) l9b.A00).run();
                        break;
                    default:
                        4HW.A1R(l9b.A00);
                        break;
                }
                i = 1972646498;
                05s.A0B(i, iA05);
                return;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                iA05 = 05s.A05(1201066312);
                ((L9E) this.A00).A03.onCancel();
                i = 248976027;
                05s.A0B(i, iA05);
                return;
            case 3:
                iA05 = 05s.A05(727282082);
                1R7 r1 = new 1R7();
                csz.A0p(view);
                r1.A00 = view;
                ((MYM) this.A00).A03.invoke(r1);
                i = -1539009673;
                05s.A0B(i, iA05);
                return;
            case 4:
                iA05 = 05s.A05(-1294329702);
                ((Runnable) this.A00).run();
                i = -555486729;
                05s.A0B(i, iA05);
                return;
            case 5:
                iA05 = 05s.A05(-1533471886);
                5nA r2 = ((LHG) this.A00).A04;
                if (r2 != null) {
                    1R7 r0 = new 1R7();
                    csz.A0p(view);
                    r0.A00 = view;
                    r2.A00(r0);
                }
                i = 2092574500;
                05s.A0B(i, iA05);
                return;
            case 6:
                iA05 = 05s.A05(-1966211508);
                5nA r3 = ((LHG) this.A00).A05;
                if (r3 != null) {
                    1R7 r4 = new 1R7();
                    csz.A0p(view);
                    r4.A00 = view;
                    r3.A00(r4);
                }
                i = 897649607;
                05s.A0B(i, iA05);
                return;
            case 7:
                iA05 = 05s.A05(-1623318552);
                1R7 r5 = new 1R7();
                csz.A0p(view);
                r5.A00 = view;
                ((LHG) this.A00).A03.A00(r5);
                i = -343185126;
                05s.A0B(i, iA05);
                return;
            case 8:
                iA05 = 05s.A05(-390724464);
                MetaAIVoiceNuxFragment metaAIVoiceNuxFragment = (MetaAIVoiceNuxFragment) this.A00;
                Gq9 gq9 = MigBottomSheetDialogFragment.A00;
                C4668MYq c4668MYq = metaAIVoiceNuxFragment.A00;
                if (c4668MYq != null) {
                    FOAMessagingAiVoiceLogger fOAMessagingAiVoiceLogger = c4668MYq.A06;
                    if (fOAMessagingAiVoiceLogger != null) {
                        fOAMessagingAiVoiceLogger.markerPointConsentFlowSuccess();
                    }
                    19I.A0H(c4668MYq.A04);
                    5zE.A0G(c4668MYq.A02, c4668MYq.A03, "continue");
                    c4668MYq.A07.invoke((Object) null);
                }
                metaAIVoiceNuxFragment.A1P();
                i = -426534723;
                05s.A0B(i, iA05);
                return;
            case 9:
                iA05 = 05s.A05(1909467351);
                AbstractC1600L6t.A1W(this.A00);
                i = -1232677251;
                05s.A0B(i, iA05);
                return;
            case 10:
                iA05 = 05s.A05(1464042078);
                C4685MZo c4685MZo = ((MYA) this.A00).A00;
                if (c4685MZo != null && (wgL2 = c4685MZo.A01) != null) {
                    wgL2.dismiss();
                }
                i = -746494127;
                05s.A0B(i, iA05);
                return;
            case 11:
                iA05 = 05s.A05(-447888151);
                C4685MZo c4685MZo2 = ((MYB) this.A00).A00;
                if (c4685MZo2 != null && (wgL = c4685MZo2.A01) != null) {
                    wgL.dismiss();
                }
                i = -2007033847;
                05s.A0B(i, iA05);
                return;
            case 12:
                iA05 = 05s.A05(-1425142409);
                ((09m) this.A00).A1O();
                i = 791201628;
                05s.A0B(i, iA05);
                return;
            case 13:
                iA05 = 05s.A05(-1145309397);
                4HW.A1R(this.A00);
                i = 1897580833;
                05s.A0B(i, iA05);
                return;
            case 14:
                iA05 = 05s.A05(-532350088);
                LCZ lcz = (LCZ) this.A00;
                float f = NestedScrollView.A0T;
                NSH nsh = lcz.A07;
                if (nsh != null) {
                    ((AlP) ((C5774MvK) nsh).A00).A07.AmZ(DeactivatePluginsAndSoftInputEvent.A03);
                }
                i = -1587615142;
                05s.A0B(i, iA05);
                return;
            case 15:
                iA05 = 05s.A05(-1703401440);
                C1731LCa c1731LCa = (C1731LCa) this.A00;
                float f2 = NestedScrollView.A0T;
                NSH nsh2 = c1731LCa.A06;
                if (nsh2 != null) {
                    ((AlP) ((C5774MvK) nsh2).A00).A07.AmZ(DeactivatePluginsAndSoftInputEvent.A03);
                }
                i = 571682931;
                05s.A0B(i, iA05);
                return;
            case 16:
                iA05 = 05s.A05(139432364);
                TopicSubscriptionDigestBottomSheet.A06((TopicSubscriptionDigestBottomSheet) this.A00);
                i = -1484861397;
                05s.A0B(i, iA05);
                return;
            case 17:
                iA05 = 05s.A05(560337314);
                TopicSubscriptionDigestBottomSheet topicSubscriptionDigestBottomSheet = (TopicSubscriptionDigestBottomSheet) this.A00;
                Gq9 gq10 = MigBottomSheetDialogFragment.A00;
                ViewFlipper viewFlipper = topicSubscriptionDigestBottomSheet.A00;
                if (viewFlipper != null && viewFlipper.getDisplayedChild() != 1) {
                    Bundle bundle = ((Fragment) topicSubscriptionDigestBottomSheet).mArguments;
                    String strValueOf = null;
                    int size = MRY.A00(bundle != null ? bundle.getString("sources_json") : null).size();
                    Bundle bundle2 = ((Fragment) topicSubscriptionDigestBottomSheet).mArguments;
                    if (bundle2 != null) {
                        long j = bundle2.getLong("subscription_id", 0L);
                        if (Long.valueOf(j).longValue() != 0) {
                            strValueOf = String.valueOf(j);
                        }
                    }
                    C5227Mk6 c5227Mk6A03 = TopicSubscriptionDigestBottomSheet.A03(topicSubscriptionDigestBottomSheet);
                    if (c5227Mk6A03 != null) {
                        C5227Mk6.A00(c5227Mk6A03, null, Integer.valueOf(size), null, strValueOf, null, 131, 1);
                    }
                    TranslateAnimation translateAnimation = new TranslateAnimation(2, 1.0f, 2, 0.0f, 2, 0.0f, 2, 0.0f);
                    translateAnimation.setDuration(250L);
                    viewFlipper.setInAnimation(translateAnimation);
                    TranslateAnimation translateAnimation2 = new TranslateAnimation(2, 0.0f, 2, -1.0f, 2, 0.0f, 2, 0.0f);
                    translateAnimation2.setDuration(250L);
                    viewFlipper.setOutAnimation(translateAnimation2);
                    viewFlipper.setDisplayedChild(1);
                    topicSubscriptionDigestBottomSheet.A24().setVisibility(8);
                    topicSubscriptionDigestBottomSheet.A02 = true;
                }
                i = -1284683114;
                05s.A0B(i, iA05);
                return;
            case 18:
                iA05 = 05s.A05(793190928);
                BOc bOc = ((C1645L8m) this.A00).A02;
                if (bOc != null) {
                    bOc.A00();
                }
                i = 234471463;
                05s.A0B(i, iA05);
                return;
            case 19:
                iA05 = 05s.A05(1093347966);
                12E r6 = new 12E();
                String strA00 = 18j.A00(6);
                LruCache lruCache = 09E.A00;
                r6.E8G(((1PS) this.A00).A0B, Uri.parse(strA00));
                i = -1922035250;
                05s.A0B(i, iA05);
                return;
            case 20:
                iA05 = 05s.A05(2008833568);
                LFP lfp = (LFP) this.A00;
                View view2 = lfp.A02;
                if (view2 != null) {
                    Set set = lfp.A0B;
                    if (set.isEmpty() || lfp.A08) {
                        i = 169821416;
                    } else {
                        19I.A0H(lfp.A0A);
                        FbUserSession fbUserSession = lfp.A03;
                        if (fbUserSession == null) {
                            18k.A1I();
                        } else {
                            String str = lfp.A05;
                            String str2 = (String) lfp.A0C.getValue();
                            Long lA1S = Skh.A1S(lfp.A06);
                            List listA1O = QJb.A1O(set);
                            csz.A0o(str);
                            csz.A0f(str2);
                            csz.A0q(listA1O, 4);
                            0K2 r7 = 1Nf.A01(fbUserSession).A5Z(18j.A00(2976));
                            if (r7.isSampled()) {
                                r7.A9w("page_id", str);
                                r7.A9w("local_call_id", str2);
                                r7.A8Y("peer_id", lA1S);
                                r7.AAF("survey_selected_options", listA1O);
                                r7.EAs();
                            }
                            TextView textViewA0K = AbstractC1600L6t.A0K(view2, 2131431259);
                            textViewA0K.setText(2132039072);
                            064.A0M(textViewA0K, true);
                            View viewFindViewById = view2.findViewById(2131432628);
                            csz.A0p(viewFindViewById);
                            viewFindViewById.setVisibility(4);
                            CoC coC = lfp.A04;
                            if (coC != null) {
                                BOX.A06(coC.A00, ANQ.A00(172), 3000L);
                            }
                            lfp.A08 = true;
                            i = -1775001825;
                        }
                    }
                    break;
                } else {
                    i = -514337747;
                }
                05s.A0B(i, iA05);
                return;
            case 21:
                iA05 = 05s.A05(-695550224);
                ((Dialog) this.A00).dismiss();
                i = -1396927353;
                05s.A0B(i, iA05);
                return;
            case 22:
                iA05 = 05s.A05(2078866539);
                InterfaceC6660NQf interfaceC6660NQf = ((LFI) this.A00).A02;
                if (interfaceC6660NQf != null) {
                    AttachReceiptActivity.A1I((AttachReceiptActivity) interfaceC6660NQf);
                }
                i = -1161022142;
                05s.A0B(i, iA05);
                return;
            case 23:
                iA05 = 05s.A05(34650389);
                LFb lFb = (LFb) this.A00;
                LithoView lithoView = lFb.A00;
                if (lithoView != null) {
                    lithoView.A0z();
                    LFb.A01(lFb, true);
                    InterfaceC6660NQf interfaceC6660NQf2 = lFb.A01;
                    if (interfaceC6660NQf2 != null) {
                        AttachReceiptActivity attachReceiptActivity = (AttachReceiptActivity) interfaceC6660NQf2;
                        LFY lfyA0a = attachReceiptActivity.DCY().A0a(LFY.__redex_internal_original_name);
                        if (lfyA0a != null) {
                            Rnr rnrA1H = AttachReceiptActivity.A1H(attachReceiptActivity);
                            if (attachReceiptActivity.A00 == null) {
                                18k.A1I();
                            } else {
                                rnrA1H.A03(MDA.MCOM_ATTACH_RECEIPTS_TIER_2_FUNNEL, "delete_photo");
                                lfyA0a.A00 = null;
                                if (lfyA0a.A02 != null) {
                                    lfyA0a.A06 = false;
                                    LFY.A01(lfyA0a);
                                }
                            }
                        }
                    }
                    break;
                }
                i = -1467844864;
                05s.A0B(i, iA05);
                return;
            case 24:
                iA05 = 05s.A05(908396468);
                InterfaceC6660NQf interfaceC6660NQf3 = ((LFb) this.A00).A01;
                if (interfaceC6660NQf3 != null) {
                    ?? r8 = (AttachReceiptActivity) interfaceC6660NQf3;
                    Rnr rnrA1H2 = AttachReceiptActivity.A1H(r8);
                    if (r8.A00 == null) {
                        18k.A1I();
                    } else {
                        rnrA1H2.A03(MDA.MCOM_ATTACH_RECEIPTS_TIER_2_FUNNEL, "photo_picker_opened");
                        18l.A0Q().A09((Activity) r8, new Intent((Context) r8, (Class<?>) AttachReceiptPhotoPickerActivity.class), 1);
                    }
                    break;
                }
                i = 2075111343;
                05s.A0B(i, iA05);
                return;
            case 25:
                iA05 = 05s.A05(-851998590);
                FbFragmentActivity fbFragmentActivity = ((LFM) this.A00).A02;
                if (fbFragmentActivity != null) {
                    FbFragmentActivity fbFragmentActivity2 = fbFragmentActivity;
                    fbFragmentActivity2.setResult(0);
                    fbFragmentActivity2.finish();
                }
                i = -583988653;
                05s.A0B(i, iA05);
                return;
            case 26:
                iA05 = 05s.A05(213439247);
                InterfaceC6662NQh interfaceC6662NQh = ((LFM) this.A00).A02;
                if (interfaceC6662NQh != null) {
                    ?? r9 = (AttachReceiptPhotoPickerActivity) interfaceC6662NQh;
                    String str3 = r9.A00;
                    if (str3 == null || str3.length() == 0) {
                        str3 = "";
                    }
                    Intent intent = new Intent();
                    intent.putExtra("selected_photo_uri", str3);
                    0jl.A03((Activity) r9, intent, -1);
                    r9.finish();
                }
                i = -544640906;
                05s.A0B(i, iA05);
                return;
            case 27:
                iA05 = 05s.A05(942183077);
                LEX lex = (LEX) this.A00;
                CallerContext callerContext = LEX.A09;
                LE2 le2 = lex.A02;
                Rnr rnr = (Rnr) 19I.A0F(le2.A01);
                FbUserSession fbUserSession2 = le2.A00;
                rnr.A03(MDA.MCOM_ATTACH_RECEIPTS_TIER_2_FUNNEL, "copy_pressed");
                LEX lex2 = le2.A02;
                if (lex2 != null) {
                    csz.A0q(fbUserSession2, 0);
                    ?? r10 = lex2.A04;
                    r10.A0b(18l.A08((View) r10), false);
                    lex2.A00.removeCallbacks(lex2.A08);
                }
                le2.A02 = lex;
                csz.A0q(fbUserSession2, 0);
                BetterTextView betterTextView = lex.A06;
                if (betterTextView != null) {
                    CharSequence text = betterTextView.getText();
                    csz.A0a(text);
                    if (text.length() > 0) {
                        ?? r11 = lex.A04;
                        Context context = r11.getContext();
                        Object systemService = context.getSystemService("clipboard");
                        csz.A0t(systemService, Fv2.A00(5));
                        ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("Copied Text", betterTextView.getText()));
                        r11.A0b(context, true);
                        lex.A00.postDelayed(lex.A08, 3000L);
                    }
                }
                BankAccountDetail bankAccountDetail = lex.A03;
                if (bankAccountDetail != null) {
                    String str4 = bankAccountDetail.A02;
                    if (str4 == null || str4.length() == 0) {
                        c5248MkY = le2.A03;
                        if (c5248MkY != null) {
                            WlN wlN = c5248MkY.A02;
                            xewA00 = Xew.A00();
                            yz2 = ((XcF) wlN).A0E;
                            synchronized (xewA00.A03) {
                                zA03 = Xew.A03(yz2, xewA00);
                                break;
                            }
                            if (zA03) {
                                c5248MkY2 = le2.A03;
                                if (c5248MkY2 != null) {
                                    c5248MkY2.A02.A07(3);
                                }
                                le2.A03 = null;
                            }
                        }
                    } else {
                        try {
                            PackageManager packageManager = 18l.A08(lex.A04).getPackageManager();
                            if (packageManager != null) {
                                packageManager.getPackageInfo(str4, 0);
                                View view3 = ((5p2) lex).A0I;
                                csz.A0Z(view3);
                                Context contextA08 = 18l.A08(lex.A04);
                                BankAccountDetail bankAccountDetail2 = lex.A03;
                                C5248MkY c5248MkYA01 = C5248MkY.A01(view3, 4HW.A0x(contextA08, bankAccountDetail2 != null ? bankAccountDetail2.A04 : null, 2132033620), -1);
                                le2.A03 = c5248MkYA01;
                                c5248MkYA01.A02.A0D(new ViewOnClickListenerC5440Mpv(lex, le2, str4, 2), c5248MkYA01.A00.getString(2132033619));
                                C5248MkY c5248MkY3 = le2.A03;
                                if (c5248MkY3 != null) {
                                    Dhk.A0D(((XcF) c5248MkY3.A02).A0C, 2131431809).setMaxLines(3);
                                }
                                C5248MkY c5248MkY4 = le2.A03;
                                if (c5248MkY4 != null) {
                                    c5248MkY4.A03();
                                }
                            } else {
                                c5248MkY = le2.A03;
                                if (c5248MkY != null) {
                                    WlN wlN2 = c5248MkY.A02;
                                    xewA00 = Xew.A00();
                                    yz2 = ((XcF) wlN2).A0E;
                                    synchronized (xewA00.A03) {
                                        zA03 = Xew.A03(yz2, xewA00);
                                        if (zA03) {
                                            c5248MkY2 = le2.A03;
                                            if (c5248MkY2 != null) {
                                                c5248MkY2.A02.A07(3);
                                            }
                                            le2.A03 = null;
                                        }
                                    }
                                }
                            }
                        } catch (PackageManager.NameNotFoundException unused) {
                        }
                    }
                }
                i = -2118385439;
                05s.A0B(i, iA05);
                return;
            case 28:
                iA05 = 05s.A05(624693871);
                C1789LFg c1789LFg = (C1789LFg) this.A00;
                int i2 = C1789LFg.A0K;
                Nsm nsm = c1789LFg.A04;
                if (nsm != null) {
                    DPY dpyA0V = 18l.A0V(nsm.A1j());
                    while (dpyA0V.hasNext()) {
                        ThreadKey threadKey = (ThreadKey) dpyA0V.next();
                        Nsm nsm2 = c1789LFg.A04;
                        if (nsm2 != null) {
                            nsm2.A1k(threadKey, false);
                        }
                    }
                }
                LDJ ldj = c1789LFg.A08;
                if (ldj != null) {
                    Nsm nsm3 = c1789LFg.A04;
                    ImmutableSet immutableSetA1j = nsm3 != null ? nsm3.A1j() : null;
                    NotesAudienceControlType notesAudienceControlType = c1789LFg.A09;
                    if (notesAudienceControlType != null) {
                        ldj.A00(notesAudienceControlType, immutableSetA1j);
                        i = 939206117;
                        05s.A0B(i, iA05);
                        return;
                    }
                    csz.A0x("selectedOptionTag");
                } else {
                    AbstractC1600L6t.A1B();
                }
                break;
            case 29:
                iA05 = 05s.A05(1534262671);
                C5045Mfw c5045Mfw = ((L9j) this.A00).A0E;
                if (c5045Mfw != null && c5045Mfw.A0D) {
                    C5045Mfw.A00(c5045Mfw);
                }
                i = 1092764603;
                05s.A0B(i, iA05);
                return;
            case 30:
                iA05 = 05s.A05(437315897);
                ANR.A1M(this.A00, view);
                i = 746231777;
                05s.A0B(i, iA05);
                return;
            case 31:
                iA05 = 05s.A05(-780275937);
                ((C3658Lwe) this.A00).A03.invoke();
                i = 113342169;
                05s.A0B(i, iA05);
                return;
            case 32:
                iA05 = 05s.A05(778109999);
                ANR.A1M(this.A00, view);
                i = -595898965;
                05s.A0B(i, iA05);
                return;
            case 33:
                iA05 = 05s.A05(-376307758);
                ((09m) this.A00).A1O();
                i = -1308321650;
                05s.A0B(i, iA05);
                return;
            case 34:
                iA05 = 05s.A05(85148547);
                ((L7J) this.A00).A02.invoke();
                i = -1301172951;
                05s.A0B(i, iA05);
                return;
            case 35:
                iA05 = 05s.A05(-733316273);
                for (C5232MkB c5232MkB : ((LCI) this.A00).A04) {
                    synchronized (c5232MkB) {
                        Dialog dialog = c5232MkB.A00;
                        if (dialog != null) {
                            dialog.dismiss();
                            c5232MkB.A00 = null;
                        }
                    }
                }
                i = 1865114061;
                05s.A0B(i, iA05);
                return;
            default:
                iA05 = 05s.A05(-881369581);
                Function0 function0 = ((C5314MmH) this.A00).A06;
                if (function0 != null) {
                    function0.invoke();
                }
                i = -426655445;
                05s.A0B(i, iA05);
                return;
        }
        throw 0S4.createAndThrow();
    }
}
