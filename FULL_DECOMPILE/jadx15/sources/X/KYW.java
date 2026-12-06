package X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.nativepagereply.faq.data.model.AutomatedResponseCustomQuestionListModel;
import com.facebook.messaging.nativepagereply.faq.data.model.AutomatedResponseCustomQuestionSettingModel;
import com.facebook.messaging.neue.nux.NeueNuxActivity;
import com.facebook.payments.p2m.attachreceipt.AttachReceiptActivity;
import com.facebook.payments.p2m.attachreceipt.models.BankAccountDetail;
import com.facebook.payments.p2m.attachreceipt.models.BankDetailsComponent;
import com.facebook.payments.p2m.attachreceipt.models.ConfirmButtonComponent;
import com.facebook.payments.p2m.attachreceipt.models.PhotoUploadComponent;
import com.facebook.xapp.messaging.reactions.model.Reaction;
import com.facebook.xapp.messaging.reactions.multi.model.MessageReactionCount;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KYW implements 655 {
    public final int $t;
    public final Object A00;
    public final String A01;

    public KYW(String str, int i, Function1 function1) {
        this.$t = i;
        if (6 - i != 0) {
            this.A00 = function1;
            this.A01 = str;
        } else {
            this.A01 = str;
            this.A00 = function1;
        }
    }

    public void Edf(Throwable th) {
        Function1 function1;
        Boolean bool;
        switch (this.$t) {
            case 0:
                csz.A0q(th, 0);
                0sS.A0I("GemstoneGenAIMatchmakerFeedbackSender", 0SF.A0b("Failed to submit feedback, kind=", this.A01), th);
                ((fum) this.A00).invoke(false, th);
                return;
            case TonePalette.NEUTRAL /* 1 */:
                0sS.A0H(K4f.A07, "Server error", th);
                return;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                Jm1.A00((Jm1) this.A00, 001.A0L(), this.A01);
                return;
            case 3:
            default:
                return;
            case 4:
                Hv1 hv1 = (Hv1) this.A00;
                ConcurrentHashMap concurrentHashMap = hv1.A01;
                String str = this.A01;
                Hv5 hv5 = Hv5.A02;
                concurrentHashMap.put(str, hv5);
                Hv1.A00(hv5, hv1, str);
                return;
            case 5:
                Jrl jrl = (Jrl) this.A00;
                ConcurrentHashMap concurrentHashMap2 = jrl.A02;
                String str2 = this.A01;
                Boolean boolA0L = 001.A0L();
                concurrentHashMap2.put(str2, boolA0L);
                Jrl.A00(jrl, boolA0L, str2);
                return;
            case 6:
                csz.A0q(th, 0);
                0sS.A0N("MessengerNotificationSettingMutator", th, 0SF.A0b("mutate failed for ", this.A01));
                function1 = (Function1) this.A00;
                bool = false;
                break;
            case 7:
                csz.A0n(th);
                0sS.A0H(this.A01, "Minos key prefetch failed", th);
                function1 = (Function1) this.A00;
                bool = JE3.A02;
                break;
            case 8:
                csz.A0n(th);
                JVm jVm = (JVm) this.A00;
                ((JuO) 19I.A0F(jVm.A03)).A04(0SF.A0y("Location: BusinessInboxFAQDetailsFetcher, Entry Point: ", this.A01, ", Error Message: Fail to fetch FAQ details, ", th.getMessage()));
                jVm.A05 = "failure";
                return;
            case 9:
                JUi jUi = (JUi) this.A00;
                jUi.A04.remove(this.A01);
                return;
            case 10:
                ((InterfaceC0702KoF) this.A00).EXa();
                return;
        }
        function1.invoke(bool);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:157:0x0356 A[Catch: all -> 0x0363, TRY_LEAVE, TryCatch #1 {, blocks: (B:141:0x0311, B:146:0x0324, B:147:0x0330, B:150:0x033d, B:152:0x0343, B:155:0x0350, B:157:0x0356), top: B:242:0x0311 }] */
    /* JADX WARN: Code duplicated, block: B:244:0x037c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) throws 0S4 {
        InterfaceC1410Kzh interfaceC1410Kzh;
        Rj9 rj9;
        L38 l38;
        InterfaceC1207KwQ interfaceC1207KwQB4o;
        ImmutableList immutableListCQb;
        Function1 function1;
        Boolean boolValueOf;
        InterfaceC1152KvX interfaceC1152KvX;
        InterfaceC1151KvW interfaceC1151KvWDgu;
        InterfaceC0918Krl interfaceC0918Krl;
        InterfaceC0917Krk interfaceC0917KrkDaP;
        Hv5 hv5D2l;
        InterfaceC0924Krr interfaceC0924Krr;
        InterfaceC0923Krq interfaceC0923KrqDdm;
        InterfaceC0890KrJ interfaceC0890KrJ;
        InterfaceC0889KrI interfaceC0889KrIDaQ;
        Object objCue;
        InterfaceC1406Kzd interfaceC1406Kzd;
        InterfaceC1405Kzc interfaceC1405KzcBBU;
        int i;
        InterfaceC1453L0y interfaceC1453L0yCK2;
        InterfaceC1452L0x interfaceC1452L0xDAp;
        L59 l59AyB;
        Object obj2 = obj;
        switch (this.$t) {
            case 0:
                63B r4 = (63B) obj2;
                if (r4 != null && r4.Cue() != null) {
                    ((fum) this.A00).invoke(true, (Object) null);
                    return;
                } else {
                    0sS.A0L("GemstoneGenAIMatchmakerFeedbackSender", "Feedback mutation returned an empty response, kind=%s", new Object[]{this.A01});
                    ((fum) this.A00).invoke(false, 001.A0X("Empty feedback response"));
                    return;
                }
            case TonePalette.NEUTRAL /* 1 */:
                63B r5 = (63B) obj2;
                if (r5 != null && (objCue = r5.Cue()) != null) {
                    InterfaceC0821KqC interfaceC0821KqC = (InterfaceC0821KqC) objCue;
                    if (interfaceC0821KqC.BaB() != null) {
                        K4f k4f = (K4f) this.A00;
                        1Dn r0 = K4f.A04;
                        5jn r3 = 18n.A0E(k4f.A01).putBoolean(K4f.A05, !interfaceC0821KqC.BaB().AGg().Dvq());
                        r3.FOy(K4f.A04, this.A01);
                        r3.FOv(K4f.A06, 18m.A09(k4f.A02));
                        r3.commit();
                        return;
                    }
                }
                0sS.A0E(K4f.A07, "Empty result from server");
                return;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                63B r6 = (63B) obj2;
                Jm1.A00((Jm1) this.A00, (r6 == null || (interfaceC0890KrJ = (InterfaceC0890KrJ) r6.Cue()) == null || (interfaceC0889KrIDaQ = interfaceC0890KrJ.DaQ()) == null) ? null : Boolean.valueOf(interfaceC0889KrIDaQ.D7i()), this.A01);
                return;
            case 3:
                63B r7 = (63B) obj2;
                if (r7 == null || (interfaceC1406Kzd = (InterfaceC1406Kzd) r7.Cue()) == null || (interfaceC1405KzcBBU = interfaceC1406Kzd.BBU()) == null || !interfaceC1405KzcBBU.D2a()) {
                    return;
                }
                Context context = (Context) this.A00;
                Intent intentA0K = 18k.A0K(context, NeueNuxActivity.class);
                String str = this.A01;
                if (!"business_calling_nux".equals(str)) {
                    i = "business_calling_call_summarization_onboarding_nux".equals(str) ? 517 : 518;
                    Fv7.A16(context, intentA0K);
                    return;
                }
                intentA0K.putExtra("flow_param", 4HV.A00(i));
                Fv7.A16(context, intentA0K);
                return;
            case 4:
                63B r8 = (63B) obj2;
                if (r8 == null || (interfaceC0924Krr = (InterfaceC0924Krr) r8.Cue()) == null || (interfaceC0923KrqDdm = interfaceC0924Krr.Ddm()) == null) {
                    hv5D2l = null;
                } else {
                    hv5D2l = interfaceC0923KrqDdm.D2l();
                    if (hv5D2l != null) {
                        ((Hv1) this.A00).A01.put(this.A01, hv5D2l);
                    }
                }
                Hv1.A00(hv5D2l, (Hv1) this.A00, this.A01);
                return;
            case 5:
                63B r9 = (63B) obj2;
                Boolean boolValueOf2 = (r9 == null || (interfaceC0918Krl = (InterfaceC0918Krl) r9.Cue()) == null || (interfaceC0917KrkDaP = interfaceC0918Krl.DaP()) == null) ? null : Boolean.valueOf(interfaceC0917KrkDaP.Bq9());
                Jrl jrl = (Jrl) this.A00;
                ConcurrentHashMap concurrentHashMap = jrl.A02;
                String str2 = this.A01;
                18l.A1R(str2, concurrentHashMap, 4HX.A1Z(boolValueOf2));
                Jrl.A00(jrl, boolValueOf2, str2);
                return;
            case 6:
                63B r10 = (63B) obj2;
                Boolean boolValueOf3 = (r10 == null || (interfaceC1152KvX = (InterfaceC1152KvX) r10.Cue()) == null || (interfaceC1151KvWDgu = interfaceC1152KvX.Dgu()) == null) ? null : Boolean.valueOf(interfaceC1151KvWDgu.DBa());
                boolean zA1U = 18n.A1U(boolValueOf3);
                String str3 = this.A01;
                if (!zA1U) {
                    0sS.A0F("MessengerNotificationSettingMutator", 18n.A0U(boolValueOf3, " (success=", 001.A0w("mutate returned non-success for ", str3)));
                }
                function1 = (Function1) this.A00;
                boolValueOf = Boolean.valueOf(zA1U);
                function1.invoke(boolValueOf);
                return;
            case 7:
                boolean zA1V = 001.A1V(obj2);
                function1 = (Function1) this.A00;
                boolValueOf = zA1V ? JE3.A04 : JE3.A02;
                function1.invoke(boolValueOf);
                return;
            case 8:
                63B r11 = (63B) obj2;
                JVm jVm = (JVm) this.A00;
                ((JuO) 19I.A0F(jVm.A03)).A03(0SF.A0o("Location: BusinessInboxFAQDetailsFetcher, Entry Point: ", this.A01, ", Success Message: Fetch FAQ list successfully"));
                AutomatedResponseCustomQuestionListModel automatedResponseCustomQuestionListModel = null;
                AutomatedResponseCustomQuestionSettingModel automatedResponseCustomQuestionSettingModel = null;
                if (r11 != null && (l38 = (L38) r11.Cue()) != null) {
                    ImmutableList immutableListCX1 = l38.CX1();
                    if (immutableListCX1 != null) {
                        ImmutableList.Builder builder = ImmutableList.builder();
                        int i2 = 0;
                        for (Object obj3 : immutableListCX1) {
                            int i3 = i2 + 1;
                            if (i2 < 0) {
                                3Bc.A0L();
                                throw 0S4.createAndThrow();
                            }
                            builder.add(jVm.A00(((InterfaceC1208KwR) obj3).AOR(), i2));
                            i2 = i3;
                        }
                        ImmutableList.of();
                        ImmutableList immutableListBuild = builder.build();
                        2nh.A06(immutableListBuild, "questions");
                        automatedResponseCustomQuestionListModel = new AutomatedResponseCustomQuestionListModel(immutableListBuild);
                    }
                    L37 l37CWi = l38.CWi();
                    if (l37CWi != null && (interfaceC1207KwQB4o = l37CWi.B4o()) != null && (immutableListCQb = interfaceC1207KwQB4o.CQb()) != null) {
                        JFw jFwCWy = l37CWi.CWy();
                        Iterator it = immutableListCQb.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                InterfaceC1206KwP interfaceC1206KwP = (InterfaceC1206KwP) it.next();
                                if (interfaceC1206KwP.AOQ().DM5() == JGH.A02) {
                                    InterfaceC1545L4m interfaceC1545L4mAOQ = interfaceC1206KwP.AOQ();
                                    ImmutableList.of();
                                    ImmutableList immutableListCd9 = interfaceC1545L4mAOQ.Cd9();
                                    ImmutableList.Builder builder2 = ImmutableList.builder();
                                    DPY dpyA0V = 18l.A0V(immutableListCd9);
                                    while (dpyA0V.hasNext()) {
                                        builder2.add(dpyA0V.next().toString());
                                    }
                                    automatedResponseCustomQuestionSettingModel = new AutomatedResponseCustomQuestionSettingModel(393.A00(builder2), interfaceC1545L4mAOQ.getId(), interfaceC1545L4mAOQ.Cd9().contains(JFq.A02), 001.A1W(jFwCWy, JFw.A02));
                                }
                            } else {
                                automatedResponseCustomQuestionSettingModel = null;
                            }
                        }
                    }
                }
                BuU buU = (BuU) 19I.A0F(jVm.A02);
                synchronized (buU) {
                    String strA02 = automatedResponseCustomQuestionSettingModel != null ? ((7xU) 19I.A0F(buU.A01)).A02(automatedResponseCustomQuestionSettingModel) : "";
                    String strA03 = automatedResponseCustomQuestionListModel != null ? ((7xU) 19I.A0F(buU.A01)).A02(automatedResponseCustomQuestionListModel) : "";
                    String strDA3 = BuU.A00(buU).DA3(buU.A02);
                    if (strDA3 == null) {
                        strDA3 = "";
                    }
                    if (strDA3.equals(strA03)) {
                        String strDA4 = BuU.A00(buU).DA3(buU.A03);
                        if (!(strDA4 != null ? strDA4 : "").equals(strA02)) {
                            BuU.A01(automatedResponseCustomQuestionSettingModel, buU, false);
                            buU.A03(automatedResponseCustomQuestionListModel);
                        }
                    } else {
                        BuU.A01(automatedResponseCustomQuestionSettingModel, buU, false);
                        buU.A03(automatedResponseCustomQuestionListModel);
                    }
                    break;
                }
                jVm.A05 = "success";
                return;
            case 9:
                JUi jUi = (JUi) this.A00;
                String str4 = this.A01;
                Jlq jlq = (Jlq) 19I.A0F(jUi.A01);
                synchronized (jlq) {
                    if (obj == null) {
                        obj2 = jlq.A02;
                        rj9 = jlq.A01;
                        synchronized (rj9) {
                            Rj9.A00(rj9, str4, obj2, rj9.A01.now());
                        }
                    } else {
                        rj9 = jlq.A01;
                        synchronized (rj9) {
                            Rj9.A00(rj9, str4, obj2, rj9.A01.now());
                        }
                    }
                    throw th;
                }
                jUi.A04.remove(str4);
                return;
            case 10:
                63B r12 = (63B) obj2;
                if (r12 != null && (interfaceC1410Kzh = (InterfaceC1410Kzh) r12.Cue()) != null && interfaceC1410Kzh.CSr() != null) {
                    L58 l58CSr = interfaceC1410Kzh.CSr();
                    L57 l57B7I = l58CSr != null ? l58CSr.B7I() : null;
                    BankDetailsComponent bankDetailsComponent = null;
                    if (l57B7I != null) {
                        String strDJW = l57B7I.DJW();
                        String strDBP = l57B7I.DBP();
                        ImmutableList immutableListB7K = l57B7I.B7K();
                        ImmutableList.Builder builder3 = ImmutableList.builder();
                        DPY dpyA0V2 = 18l.A0V(immutableListB7K);
                        while (dpyA0V2.hasNext()) {
                            L63 l63 = (L63) dpyA0V2.next();
                            String strB7L = l63.B7L();
                            String strB7J = l63.B7J();
                            String strAtt = l63.Att();
                            String strAtw = l63.Atw();
                            String strAza = l63.Aza();
                            if (strB7L != null && strB7J != null && strAtw != null) {
                                builder3.add(new BankAccountDetail(strAtt, strAtw, strAza, strB7J, strB7L));
                            }
                        }
                        ImmutableList immutableListA00 = 393.A00(builder3);
                        if (strDJW != null && strDBP != null && !immutableListA00.isEmpty()) {
                            ImmutableList.of();
                            bankDetailsComponent = new BankDetailsComponent();
                            bankDetailsComponent.A00 = immutableListA00;
                            bankDetailsComponent.A01 = strDBP;
                            bankDetailsComponent.A02 = strDJW;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        }
                    }
                    L58 l58CSr2 = interfaceC1410Kzh.CSr();
                    InterfaceC1517L3k interfaceC1517L3kDOm = l58CSr2 != null ? l58CSr2.DOm() : null;
                    PhotoUploadComponent photoUploadComponent = null;
                    if (interfaceC1517L3kDOm != null) {
                        String strDJW2 = interfaceC1517L3kDOm.DJW();
                        String strDBP2 = interfaceC1517L3kDOm.DBP();
                        if (strDJW2 != null && strDBP2 != null) {
                            photoUploadComponent = new PhotoUploadComponent();
                            photoUploadComponent.A00 = strDBP2;
                            photoUploadComponent.A01 = strDJW2;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        }
                    }
                    L58 l58CSr3 = interfaceC1410Kzh.CSr();
                    InterfaceC1516L3j interfaceC1516L3jBKm = l58CSr3 != null ? l58CSr3.BKm() : null;
                    ConfirmButtonComponent confirmButtonComponent = null;
                    if (interfaceC1516L3jBKm != null) {
                        String strBBc = interfaceC1516L3jBKm.BBc();
                        String strBXJ = interfaceC1516L3jBKm.BXJ();
                        if (strBBc != null && strBXJ != null) {
                            confirmButtonComponent = new ConfirmButtonComponent();
                            confirmButtonComponent.A00 = strBXJ;
                            confirmButtonComponent.A01 = strBBc;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        }
                    }
                    if (bankDetailsComponent != null && photoUploadComponent != null && confirmButtonComponent != null) {
                        InterfaceC0702KoF interfaceC0702KoF = (InterfaceC0702KoF) this.A00;
                        String str5 = this.A01;
                        AttachReceiptActivity attachReceiptActivity = (AttachReceiptActivity) interfaceC0702KoF;
                        Rnr rnrA1H = AttachReceiptActivity.A1H(attachReceiptActivity);
                        if (attachReceiptActivity.A00 == null) {
                            18k.A1I();
                            throw 0S4.createAndThrow();
                        }
                        rnrA1H.A03(MDA.MCOM_ATTACH_RECEIPTS_TIER_2_FUNNEL, "load_success");
                        Fragment fragmentA0a = attachReceiptActivity.DCY().A0a(AbstractC1599L6s.A00(419));
                        if (fragmentA0a != null) {
                            HqD.A17(fragmentA0a, attachReceiptActivity.DCY());
                        }
                        LFI lfi = new LFI();
                        08j r2 = HqC.A0F(attachReceiptActivity);
                        r2.A0S(lfi, "attach_receipt_title_fragment", 2131432303);
                        r2.A06();
                        LFG lfg = new LFG();
                        Bundle bundleA06 = 001.A06();
                        bundleA06.putParcelable(AbstractC1599L6s.A00(431), bankDetailsComponent);
                        lfg.setArguments(bundleA06);
                        08j r13 = HqC.A0F(attachReceiptActivity);
                        r13.A0S(lfg, LFG.__redex_internal_original_name, 2131427801);
                        r13.A06();
                        LFb lFb = new LFb();
                        Bundle bundleA07 = 001.A06();
                        bundleA07.putParcelable(AbstractC1599L6s.A00(517), photoUploadComponent);
                        lFb.setArguments(bundleA07);
                        08j r14 = HqC.A0F(attachReceiptActivity);
                        r14.A0S(lFb, AbstractC1599L6s.A00(325), 2131432463);
                        r14.A06();
                        LFY lfy = new LFY();
                        Bundle bundleA08 = 001.A06();
                        bundleA08.putString(4HV.A00(313), str5);
                        bundleA08.putParcelable(AbstractC1599L6s.A00(446), confirmButtonComponent);
                        lfy.setArguments(bundleA08);
                        08j r15 = HqC.A0F(attachReceiptActivity);
                        r15.A0S(lfy, AbstractC1599L6s.A00(324), 2131428509);
                        r15.A06();
                        return;
                    }
                }
                ((InterfaceC0702KoF) this.A00).EXa();
                return;
            default:
                63B r16 = (63B) obj2;
                csz.A0q(r16, 0);
                InterfaceC1454L0z interfaceC1454L0z = (InterfaceC1454L0z) r16.Cue();
                if (interfaceC1454L0z == null || (interfaceC1453L0yCK2 = interfaceC1454L0z.CK2()) == null || (interfaceC1452L0xDAp = interfaceC1453L0yCK2.DAp()) == null || (l59AyB = interfaceC1452L0xDAp.AyB()) == null) {
                    return;
                }
                fum fumVar = (fum) this.A00;
                String str6 = this.A01;
                ImmutableList<InterfaceC1531L3y> immutableListCp6 = l59AyB.Cp6();
                ArrayList arrayListA0z = 001.A0z();
                for (InterfaceC1531L3y interfaceC1531L3y : immutableListCp6) {
                    String strCoW = interfaceC1531L3y.CoW();
                    if (strCoW != null) {
                        arrayListA0z.add(new MessageReactionCount(new Reaction(strCoW, 0Rv.A00), (String) null, (String) null, interfaceC1531L3y.getCount(), 0L, false));
                    }
                }
                fumVar.invoke(str6, new GDK(ImmutableList.copyOf(arrayListA0z), l59AyB.DWx(), l59AyB.DKo()));
                return;
        }
    }

    public KYW(String str, Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
        this.A01 = str;
    }

    public KYW(String str, fum fumVar, int i) {
        this.$t = i;
        if (i != 0) {
            this.A00 = fumVar;
            this.A01 = str;
        } else {
            this.A01 = str;
            this.A00 = fumVar;
        }
    }
}
