package X;

import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactEntryModel;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactValuesModel;
import com.fbpay.w3c.CardDetails;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NM6 extends Vuw implements Function0 {
    public final /* synthetic */ List $addressEntries;
    public final /* synthetic */ 2Vu $addressLine1TextInputValue;
    public final /* synthetic */ 2Vu $addressLine2TextInputValue;
    public final /* synthetic */ 1Pz $cardNumberInputHandle;
    public final /* synthetic */ 2Vu $cardNumberInputValue;
    public final /* synthetic */ 2Vu $cityTextInputValue;
    public final /* synthetic */ 1Pz $cvvInputHandle;
    public final /* synthetic */ 2Vu $cvvInputValue;
    public final /* synthetic */ 1Pz $expiryMonthYearInputHandle;
    public final /* synthetic */ 2Vu $expiryMonthYearInputValue;
    public final /* synthetic */ 2Vu $nameTextInputValue;
    public final /* synthetic */ 2Vu $selectedBillingEntryIndex;
    public final /* synthetic */ Function1 $setIsCardNumberInvalid;
    public final /* synthetic */ Function1 $setIsCvvInvalid;
    public final /* synthetic */ Function1 $setIsExpiryMonthYearInvalid;
    public final /* synthetic */ boolean $showBillingAddressForm;
    public final /* synthetic */ 2Vu $stateTextInputValue;
    public final /* synthetic */ 2Gk $this_render;
    public final /* synthetic */ 2Vu $zipCodeTextInputValue;
    public final /* synthetic */ C2736Lhk this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NM6(C2736Lhk c2736Lhk, 2Gk r3, 1Pz r4, 1Pz r5, 1Pz r6, 2Vu r7, 2Vu r8, 2Vu r9, 2Vu r10, 2Vu r11, 2Vu r12, 2Vu r13, 2Vu r14, 2Vu r15, 2Vu r16, List list, Function1 function1, Function1 function2, Function1 function3, boolean z) {
        super(0);
        this.$showBillingAddressForm = z;
        this.$nameTextInputValue = r7;
        this.$addressLine1TextInputValue = r8;
        this.$addressLine2TextInputValue = r9;
        this.$cityTextInputValue = r10;
        this.$stateTextInputValue = r11;
        this.$zipCodeTextInputValue = r12;
        this.$selectedBillingEntryIndex = r13;
        this.this$0 = c2736Lhk;
        this.$cardNumberInputValue = r14;
        this.$cvvInputValue = r15;
        this.$expiryMonthYearInputValue = r16;
        this.$setIsCardNumberInvalid = function1;
        this.$setIsExpiryMonthYearInvalid = function2;
        this.$setIsCvvInvalid = function3;
        this.$addressEntries = list;
        this.$this_render = r3;
        this.$cardNumberInputHandle = r4;
        this.$expiryMonthYearInputHandle = r5;
        this.$cvvInputHandle = r6;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:16:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:19:0x0105  */
    /* JADX WARN: Code duplicated, block: B:21:0x010b  */
    /* JADX WARN: Code duplicated, block: B:24:0x0125 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x0127  */
    /* JADX WARN: Code duplicated, block: B:27:0x012f  */
    /* JADX WARN: Code duplicated, block: B:29:0x0135  */
    /* JADX WARN: Code duplicated, block: B:30:0x0138  */
    public /* bridge */ /* synthetic */ Object invoke() {
        ContactEntryModel contactEntryModel;
        ContactValuesModel contactValuesModel;
        CardDetails cardDetailsA04;
        MDD mdd;
        boolean z = this.$showBillingAddressForm;
        2Vu r14 = this.$nameTextInputValue;
        2Vu r13 = this.$addressLine1TextInputValue;
        2Vu r10 = this.$addressLine2TextInputValue;
        2Vu r9 = this.$cityTextInputValue;
        2Vu r0 = this.$stateTextInputValue;
        2Vu r1 = this.$zipCodeTextInputValue;
        2Vu r2 = this.$selectedBillingEntryIndex;
        C2736Lhk c2736Lhk = this.this$0;
        2Vu r3 = this.$cardNumberInputValue;
        2Vu r4 = this.$cvvInputValue;
        2Vu r5 = this.$expiryMonthYearInputValue;
        Function1 function1 = this.$setIsCardNumberInvalid;
        Function1 function2 = this.$setIsExpiryMonthYearInvalid;
        Function1 function3 = this.$setIsCvvInvalid;
        List list = this.$addressEntries;
        2Gk r6 = this.$this_render;
        1Pz r7 = this.$cardNumberInputHandle;
        1Pz r8 = this.$expiryMonthYearInputHandle;
        1Pz r11 = this.$cvvInputHandle;
        ContactValuesModel contactValuesModel2 = null;
        Boolean boolA0M = 001.A0M();
        if (z) {
            ContactEntryModel contactEntryModelA01 = 7WK.A01(4NS.A0M(new 02y[]{02y.A00("name", r14.getValue()), 02y.A00("address-line1", r13.getValue()), 02y.A00("address-line2", r10.getValue()), 02y.A00(7Bq.A00(195), r9.getValue()), 02y.A00(7Bq.A00(194), r0.getValue()), 02y.A00(7Bq.A00(263), r1.getValue())}));
            contactValuesModel = contactEntryModelA01.A00;
            if (!emK.A08(contactEntryModelA01, c2736Lhk.A00)) {
            }
            cardDetailsA04 = emu.A04(contactValuesModel, (String) r3.getValue(), (String) r4.getValue(), (String) r5.getValue(), (String) null, (String) null, (String) null, c2736Lhk.A00.A0I().A06.A01);
            if (Fv7.A1b(r3) && !emu.A0B(cardDetailsA04)) {
                001.A07().post(new RunnableC6291N9s(r6, r7));
                function1.invoke(boolA0M);
            } else if (Fv7.A1b(r5) && !MQY.A00(cardDetailsA04.A07, cardDetailsA04.A08)) {
                001.A07().post(new RunnableC6292N9t(r6, r8));
                function2.invoke(boolA0M);
            } else if (!Fv7.A1b(r4) || emu.A0D(cardDetailsA04, Fv3.A0x(r4))) {
                if (z) {
                    mdd = MDD.AddNew;
                } else if (r2.getValue() == null) {
                    mdd = MDD.None;
                } else {
                    mdd = MDD.Existing;
                }
                c2736Lhk.A02.invoke(cardDetailsA04, mdd);
            } else {
                001.A07().post(new RunnableC6293N9u(r6, r11));
                function3.invoke(boolA0M);
            }
            return Unit.INSTANCE;
        }
        Number number = (Number) r2.getValue();
        if (number != null && (contactEntryModel = (ContactEntryModel) list.get(number.intValue())) != null) {
            contactValuesModel2 = contactEntryModel.A00;
        }
        contactValuesModel = contactValuesModel2;
        cardDetailsA04 = emu.A04(contactValuesModel, (String) r3.getValue(), (String) r4.getValue(), (String) r5.getValue(), (String) null, (String) null, (String) null, c2736Lhk.A00.A0I().A06.A01);
        if (Fv7.A1b(r3)) {
            if (Fv7.A1b(r5)) {
                if (Fv7.A1b(r4)) {
                    if (z) {
                        mdd = MDD.AddNew;
                    } else if (r2.getValue() == null) {
                        mdd = MDD.None;
                    } else {
                        mdd = MDD.Existing;
                    }
                    c2736Lhk.A02.invoke(cardDetailsA04, mdd);
                } else {
                    if (z) {
                        mdd = MDD.AddNew;
                    } else if (r2.getValue() == null) {
                        mdd = MDD.None;
                    } else {
                        mdd = MDD.Existing;
                    }
                    c2736Lhk.A02.invoke(cardDetailsA04, mdd);
                }
            } else if (Fv7.A1b(r4)) {
                if (z) {
                    mdd = MDD.AddNew;
                } else if (r2.getValue() == null) {
                    mdd = MDD.None;
                } else {
                    mdd = MDD.Existing;
                }
                c2736Lhk.A02.invoke(cardDetailsA04, mdd);
            } else {
                if (z) {
                    mdd = MDD.AddNew;
                } else if (r2.getValue() == null) {
                    mdd = MDD.None;
                } else {
                    mdd = MDD.Existing;
                }
                c2736Lhk.A02.invoke(cardDetailsA04, mdd);
            }
        } else if (Fv7.A1b(r5)) {
            if (Fv7.A1b(r4)) {
                if (z) {
                    mdd = MDD.AddNew;
                } else if (r2.getValue() == null) {
                    mdd = MDD.None;
                } else {
                    mdd = MDD.Existing;
                }
                c2736Lhk.A02.invoke(cardDetailsA04, mdd);
            } else {
                if (z) {
                    mdd = MDD.AddNew;
                } else if (r2.getValue() == null) {
                    mdd = MDD.None;
                } else {
                    mdd = MDD.Existing;
                }
                c2736Lhk.A02.invoke(cardDetailsA04, mdd);
            }
        } else if (Fv7.A1b(r4)) {
            if (z) {
                mdd = MDD.AddNew;
            } else if (r2.getValue() == null) {
                mdd = MDD.None;
            } else {
                mdd = MDD.Existing;
            }
            c2736Lhk.A02.invoke(cardDetailsA04, mdd);
        } else {
            if (z) {
                mdd = MDD.AddNew;
            } else if (r2.getValue() == null) {
                mdd = MDD.None;
            } else {
                mdd = MDD.Existing;
            }
            c2736Lhk.A02.invoke(cardDetailsA04, mdd);
        }
        return Unit.INSTANCE;
    }
}
