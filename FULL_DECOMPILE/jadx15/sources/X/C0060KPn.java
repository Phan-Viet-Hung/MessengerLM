package X;

import android.content.Context;
import android.view.View;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.apptheme.settingssurface.AppearanceSettingActivity;
import com.facebook.messaging.nativepagereply.faq.data.model.AutomatedResponseCustomQuestionSettingModel;
import com.google.common.collect.ImmutableList;
import java.util.Set;

/* JADX INFO: renamed from: X.KPn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0060KPn implements InterfaceC0805Kpv {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final boolean A02;

    public C0060KPn(int i, Object obj, Object obj2, boolean z) {
        this.$t = i;
        this.A02 = z;
        this.A00 = obj2;
        this.A01 = obj;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.InterfaceC0805Kpv
    public final void onClick(View view) throws 0S4 {
        AutomatedResponseCustomQuestionSettingModel automatedResponseCustomQuestionSettingModel;
        switch (this.$t) {
            case 0:
                if (this.A02) {
                    EPj ePjA00 = ES7.A00((Context) this.A00, 86s.A06, (InterfaceC6707NSb) this.A01);
                    if (ePjA00 != null) {
                        ePjA00.A00();
                    }
                }
                Context context = (Context) this.A00;
                Fv7.A16(context, 18k.A0K(context, AppearanceSettingActivity.class));
                return;
            case TonePalette.NEUTRAL /* 1 */:
                2Vu r2 = (2Vu) this.A00;
                boolean z = !this.A02;
                Fv4.A1H(r2, z);
                ((Iz9) this.A01).A01.A01.A09 = z;
                return;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                2Vu r1 = (2Vu) this.A00;
                boolean z2 = !this.A02;
                Boolean boolValueOf = Boolean.valueOf(z2);
                r1.A02(boolValueOf);
                Jta jta = ((IyR) this.A01).A01;
                J3V j3v = jta.A02;
                JuO juO = j3v.A01;
                AutomatedResponseCustomQuestionSettingModel automatedResponseCustomQuestionSettingModel2 = null;
                if (juO == null) {
                    csz.A0x("faqLogger");
                    throw 0S4.createAndThrow();
                }
                String str = j3v.A03;
                if (str == null) {
                    HqA.A12();
                    throw 0S4.createAndThrow();
                }
                FbUserSession fbUserSession = juO.A00;
                0K2 r4 = 1Nf.A00(fbUserSession).A5Z(18j.A00(2540));
                if (r4.isSampled()) {
                    18k.A1M(r4, "business_inbox_faq");
                    Hxb hxb = new Hxb();
                    hxb.A03("is_faq_turned_on", boolValueOf);
                    hxb.A07("entrypoint", JuO.A00(str));
                    18o.A0I(r4, hxb, fbUserSession);
                }
                AutomatedResponseCustomQuestionSettingModel automatedResponseCustomQuestionSettingModel3 = jta.A01.A01;
                if (automatedResponseCustomQuestionSettingModel3 != null) {
                    if (z2) {
                        automatedResponseCustomQuestionSettingModel2 = Ja8.A00(automatedResponseCustomQuestionSettingModel3);
                    } else {
                        ImmutableList.of();
                        String str2 = automatedResponseCustomQuestionSettingModel3.A01;
                        ImmutableList immutableList = automatedResponseCustomQuestionSettingModel3.A00;
                        csz.A0a(immutableList);
                        Set setA1Y = QJb.A1Y(immutableList);
                        setA1Y.remove(JFq.A02.toString());
                        automatedResponseCustomQuestionSettingModel2 = new AutomatedResponseCustomQuestionSettingModel(ImmutableList.copyOf(setA1Y), str2, true, false);
                    }
                }
                BuS buS = j3v.A02;
                if (buS == null) {
                    csz.A0x("faqDetailsStorageHandler");
                    throw 0S4.createAndThrow();
                }
                buS.A03(jta.A00.A0B, j3v.A06, automatedResponseCustomQuestionSettingModel2);
                return;
            default:
                2Vu r3 = (2Vu) this.A00;
                boolean z3 = !this.A02;
                Fv4.A1H(r3, z3);
                Jta jta2 = ((IyR) this.A01).A01;
                AutomatedResponseCustomQuestionSettingModel automatedResponseCustomQuestionSettingModel4 = jta2.A01.A01;
                if (automatedResponseCustomQuestionSettingModel4 != null) {
                    ImmutableList.of();
                    String str3 = automatedResponseCustomQuestionSettingModel4.A01;
                    boolean z4 = automatedResponseCustomQuestionSettingModel4.A02;
                    ImmutableList immutableList2 = automatedResponseCustomQuestionSettingModel4.A00;
                    2nh.A06(immutableList2, "faqPlatforms");
                    automatedResponseCustomQuestionSettingModel = new AutomatedResponseCustomQuestionSettingModel(immutableList2, str3, z4, z3);
                } else {
                    automatedResponseCustomQuestionSettingModel = null;
                }
                J3V j3v2 = jta2.A02;
                BuS buS2 = j3v2.A02;
                if (buS2 == null) {
                    csz.A0x("faqDetailsStorageHandler");
                    throw 0S4.createAndThrow();
                }
                Context context2 = jta2.A00.A0B;
                KMT kmt = j3v2.A06;
                csz.A0n(context2);
                csz.A0f(kmt);
                JR6 jr6 = (JR6) 1DJ.A06(buS2.A00, 116188);
                String str4 = (automatedResponseCustomQuestionSettingModel == null || !automatedResponseCustomQuestionSettingModel.A03) ? "EXACT" : "FUZZY_EMBEDDING";
                boolean zEquals = str4.equals("FUZZY_EMBEDDING");
                FbUserSessionImpl fbUserSessionImpl = jr6.A00;
                String str5 = fbUserSessionImpl.A00;
                csz.A0o(str5);
                072 r6 = 7Br.A0K(GraphQlCallInput.A02, str4, "match_level");
                GraphQlQueryParamSet graphQlQueryParamSetA0A = HqB.A0A(r6, str5, "page_id");
                GraphQlQueryParamSet.A00(r6, graphQlQueryParamSetA0A, "input");
                HqC.A0u(jr6.A04).A04(new I1T(1, kmt, jr6, zEquals), 7ZN.A00(7Bt.A0k(1cj.A00(graphQlQueryParamSetA0A, new 1cl(IcZ.class, "BusinessInboxFuzzyMatchSettingUpdateMutation", (String) null, (String) null, "fbandroid", KjA.A00, 1752649881, 0, 4124504700L, 4124504700L, false)), fbUserSessionImpl)), "biim_fuzzy_match_setting_updating_key");
                return;
        }
    }
}
