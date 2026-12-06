package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.messaging.customthreads.threadsettings.picker.customtheme.fragment.GeneratedThemeCreationFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.composer.text.event.FocusTextEvent;
import com.facebook.xapp.messaging.composer.text.event.ReplaceTextEvent;
import com.facebook.xapp.messaging.feature.polls.events.ActivatePollCreation;
import com.facebook.xapp.messaging.generatedsticker.fragment.GeneratedStickersSearchFragment;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.meta.metaai.imagine.creation.model.ImagineCanvasParams;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.messaging.contextualtask.model.ContextualTaskParams;
import com.meta.metaai.messaging.contextualtask.model.Task;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import java.lang.ref.WeakReference;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N59 implements NT7 {
    public final /* synthetic */ long A00;
    public final /* synthetic */ View A01;
    public final /* synthetic */ FragmentActivity A02;
    public final /* synthetic */ FbUserSession A03;
    public final /* synthetic */ ThreadKey A04;
    public final /* synthetic */ MigColorScheme A05;
    public final /* synthetic */ 5Hh A06;
    public final /* synthetic */ M9B A07;

    public N59(View view, FragmentActivity fragmentActivity, FbUserSession fbUserSession, ThreadKey threadKey, MigColorScheme migColorScheme, 5Hh r6, M9B m9b, long j) {
        this.A01 = view;
        this.A05 = migColorScheme;
        this.A04 = threadKey;
        this.A00 = j;
        this.A03 = fbUserSession;
        this.A02 = fragmentActivity;
        this.A06 = r6;
        this.A07 = m9b;
    }

    @Override // X.NT7
    public void Edf(Throwable th) {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:58:0x02e5  */
    @Override // X.NT7
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) throws 0Up {
        boolean z;
        AbstractC4293MJq abstractC4293MJq = (AbstractC4293MJq) obj;
        csz.A0q(abstractC4293MJq, 0);
        View view = this.A01;
        MigColorScheme migColorScheme = this.A05;
        ThreadKey threadKey = this.A04;
        long j = this.A00;
        FbUserSession fbUserSession = this.A03;
        FragmentActivity fragmentActivity = this.A02;
        5Hh r8 = this.A06;
        List listA01 = C5271Mkx.A01(j);
        M9B m9b = this.A07;
        String str = m9b.A04;
        String str2 = m9b.A03;
        7Bs.A17(0, view, migColorScheme, threadKey);
        csz.A0i(fbUserSession);
        csz.A0j(fragmentActivity);
        csz.A0k(r8);
        csz.A0q(str, 9);
        csz.A0q(str2, 10);
        WeakReference weakReferenceA10 = 18k.A10(fragmentActivity);
        C4339MLk c4339MLk = new C4339MLk();
        c4339MLk.A01 = view;
        c4339MLk.A08 = weakReferenceA10;
        c4339MLk.A02 = fbUserSession;
        c4339MLk.A03 = threadKey;
        c4339MLk.A00 = j;
        c4339MLk.A04 = migColorScheme;
        c4339MLk.A05 = r8;
        c4339MLk.A09 = listA01;
        c4339MLk.A07 = str;
        c4339MLk.A06 = str2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (!(abstractC4293MJq instanceof M7F)) {
            if (!(abstractC4293MJq instanceof M7G)) {
                if (!(abstractC4293MJq instanceof M7E)) {
                    throw 18k.A1A();
                }
                M7E m7e = (M7E) abstractC4293MJq;
                m7e.A04.invoke();
                5Hh r4 = c4339MLk.A05;
                C4375MNc c4375MNc = m7e.A00;
                r4.Amc(new ActivatePollCreation((UAQ) null, c4375MNc.A00, c4375MNc.A01));
                return;
            }
            M7G m7g = (M7G) abstractC4293MJq;
            int iIntValue = m7g.A01.intValue();
            if (iIntValue == 8 || iIntValue == 9) {
                FragmentActivity fragmentActivity2 = (FragmentActivity) weakReferenceA10.get();
                if (fragmentActivity2 != null) {
                    m7g.A05.invoke();
                    1G9.A07(new HgB(fragmentActivity2, c4339MLk.A02, m7g.A00.A05, (5Bx) null), 1EX.A08());
                    return;
                }
                return;
            }
            if (iIntValue != 11) {
                if (iIntValue == 10) {
                    m7g.A05.invoke();
                    MRU.A00(c4339MLk.A05, m7g.A00.A05);
                    return;
                }
                return;
            }
            Context context = (Context) weakReferenceA10.get();
            if (context != null) {
                FbUserSession fbUserSession2 = c4339MLk.A02;
                boolean zA1Y = 18k.A1Y(AbstractC1603L6w.A0T(fbUserSession2), 72340898675760502L);
                M7D m7d = m7g.A00;
                Integer num = 0Rv.A00;
                String strValueOf = String.valueOf(c4339MLk.A00);
                ThreadKey threadKey2 = c4339MLk.A03;
                boolean zA1G = threadKey2.A1G();
                if (!threadKey2.A1b()) {
                    z = threadKey2.A1M();
                }
                String str3 = m7g.A02;
                String str4 = m7g.A03;
                C6616NOn c6616NOnA02 = C6616NOn.A02(c4339MLk, m7g, 72);
                C6614NOl c6614NOlA03 = C6614NOl.A03(c4339MLk, 127);
                List list = c4339MLk.A09;
                List list2 = zA1Y ? m7g.A04 : QJa.A00;
                String str5 = c4339MLk.A07;
                String str6 = c4339MLk.A06;
                csz.A0q(m7d, 0);
                csz.A0i(str3);
                csz.A0j(str4);
                csz.A0q(list2, 10);
                csz.A0q(str5, 11);
                csz.A0q(str6, 12);
                MQB mqb = new MQB();
                mqb.A00 = m7d;
                mqb.A01 = num;
                mqb.A06 = strValueOf;
                mqb.A0B = zA1G;
                mqb.A0C = z;
                mqb.A04 = str3;
                mqb.A05 = str4;
                mqb.A0A = c6616NOnA02;
                mqb.A09 = c6614NOlA03;
                mqb.A08 = list;
                mqb.A07 = list2;
                mqb.A03 = str5;
                mqb.A02 = str6;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                M92 m92 = new M92(fbUserSession2, 0Rv.A0N, 48);
                m92.A00 = fbUserSession2;
                m92.A01 = mqb;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC4958MeS.A00(context, null, null, null, AbstractC1603L6w.A0d(), null, m92, 18j.A00(1162), false);
                return;
            }
            return;
        }
        M7F m7f = (M7F) abstractC4293MJq;
        String str7 = m7f.A03;
        if (str7 == null) {
            str7 = m7f.A02;
        }
        switch (m7f.A00.intValue()) {
            case 7:
                FragmentActivity fragmentActivity3 = (FragmentActivity) weakReferenceA10.get();
                if (fragmentActivity3 != null) {
                    ThreadKey threadKey3 = c4339MLk.A03;
                    FbUserSession fbUserSession3 = c4339MLk.A02;
                    Gta gtaA00 = HCq.A00(fragmentActivity3, fbUserSession3, threadKey3);
                    Task.AnalyzeMessages analyzeMessages = Task.AnalyzeMessages.A00;
                    long j2 = gtaA00.A00;
                    boolean zA1R = threadKey3.A1R();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    QJa qJa = QJa.A00;
                    ContextualTaskParams contextualTaskParams = new ContextualTaskParams();
                    contextualTaskParams.A03 = analyzeMessages;
                    contextualTaskParams.A01 = j2;
                    contextualTaskParams.A07 = zA1R;
                    contextualTaskParams.A02 = jCurrentTimeMillis;
                    contextualTaskParams.A00 = 50;
                    contextualTaskParams.A06 = qJa;
                    contextualTaskParams.A05 = "One sec, pulling some insights together";
                    contextualTaskParams.A04 = 0Rv.A0j;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    M94 m94 = new M94(fbUserSession3, 0Rv.A00, 16);
                    m94.A00 = fbUserSession3;
                    m94.A01 = contextualTaskParams;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC4958MeS.A01(fragmentActivity3, fragmentActivity3, null, m94, 18j.A00(1184), true);
                    return;
                }
                return;
            case 8:
            case 9:
                FragmentActivity fragmentActivity4 = (FragmentActivity) weakReferenceA10.get();
                if (fragmentActivity4 != null) {
                    FbUserSession fbUserSession4 = c4339MLk.A02;
                    String str8 = m7f.A02;
                    Integer num2 = 0Rv.A01;
                    String strValueOf2 = String.valueOf(c4339MLk.A00);
                    ThreadKey threadKey4 = c4339MLk.A03;
                    boolean zA1G2 = threadKey4.A1G();
                    String str9 = threadKey4.A1R() ? "ONE_TO_ONE" : "GROUP";
                    List list3 = c4339MLk.A09;
                    Integer num3 = m7f.A01;
                    String str10 = c4339MLk.A07;
                    String str11 = c4339MLk.A06;
                    Fv6.A1X(fbUserSession4, str8, str7);
                    csz.A0l(num3);
                    csz.A0q(str10, 9);
                    csz.A0q(str11, 10);
                    M9D m9d = new M9D(fbUserSession4, 0Rv.A00, 16);
                    m9d.A00 = fbUserSession4;
                    m9d.A05 = str8;
                    m9d.A06 = str7;
                    m9d.A02 = num2;
                    m9d.A07 = strValueOf2;
                    m9d.A08 = str9;
                    m9d.A0A = zA1G2;
                    m9d.A09 = list3;
                    m9d.A01 = num3;
                    m9d.A04 = str10;
                    m9d.A03 = str11;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC4958MeS.A01(fragmentActivity4, fragmentActivity4, new N5A(c4339MLk, m7f, 2), m9d, 18j.A00(553), true);
                    return;
                }
                return;
            case 10:
            case 13:
            default:
                return;
            case 11:
                Context context2 = (Context) weakReferenceA10.get();
                if (context2 != null) {
                    FbUserSession fbUserSession5 = c4339MLk.A02;
                    ImagineSource imagineSource = ImagineSource.A0Q;
                    String strA0f = 18l.A0f();
                    String strA0f2 = 18l.A0f();
                    MetaAILoggingParams metaAILoggingParams = new MetaAILoggingParams(EnumC4229MHe.MISC, null, null, strA0f2, strA0f, null, null, null, null, null, null, null, null, null);
                    ImageAspectRatio imageAspectRatio = ImageAspectRatio.SQUARE;
                    ImagineCanvasParams imagineCanvasParams = new ImagineCanvasParams(null, imageAspectRatio, imageAspectRatio, null, imagineSource, null, metaAILoggingParams, null, null, strA0f2, strA0f, null, null, str7, null, null, null, null, null, null, null, null, null, null, null, QJa.A00, 1.0f, 6, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, true);
                    csz.A0q(fbUserSession5, 0);
                    AbstractC5294Mlo.A04(context2, fbUserSession5, imagineCanvasParams, new N4V(fbUserSession5), new N5A(c4339MLk, m7f, 1));
                    return;
                }
                return;
            case 12:
                FragmentActivity fragmentActivity5 = (FragmentActivity) weakReferenceA10.get();
                if (fragmentActivity5 != null) {
                    HRf hRf = new HRf(c4339MLk.A02, (BlueServiceOperationFactory) 190.A03(164281), 5nx.A03);
                    GeneratedStickersSearchFragment generatedStickersSearchFragmentA03 = GeneratedStickersSearchFragment.A03(c4339MLk.A03, 18l.A0f(), str7, true);
                    0YG r3 = 18k.A0N(fragmentActivity5);
                    generatedStickersSearchFragmentA03.A1L(r3, "AI_STICKER_DETERMINISTIC_ENTRYPOINT");
                    r3.A1P(new C5479MqY(0, c4339MLk, hRf, m7f), fragmentActivity5, Fv2.A00(142));
                    return;
                }
                return;
            case 14:
                if (weakReferenceA10.get() != null) {
                    C5217Mjv.A00(c4339MLk.A02, c4339MLk.A03, new NON(m7f, c4339MLk, str7, 8));
                    return;
                }
                return;
            case 15:
                FragmentActivity fragmentActivity6 = (FragmentActivity) weakReferenceA10.get();
                if (fragmentActivity6 != null) {
                    5qD r9 = (HnI) 195.A02(98652);
                    ThreadKey threadKey5 = c4339MLk.A03;
                    33k r7 = new 33k();
                    33j r2 = 33i.A00;
                    MigColorScheme migColorScheme2 = c4339MLk.A04;
                    1cf r5 = new 1cf();
                    r5.A01 = false;
                    r7.A0T = 33j.A00(Fv9.A1W(r5, migColorScheme2, true));
                    r7.A0S = 1445431836365195L;
                    GeneratedThemeCreationFragment.A03(threadKey5, new ThreadThemeInfo(r7), 18k.A1Y(5qD.A00(r9), 36318058773492522L) ? 0Rv.A04 : 0Rv.A15, 18l.A0f(), str7, C1629L7w.A03(m7f, 131), false, true, false, false, false).A1L(fragmentActivity6.DCY(), "DETERMINISTIC_ENTRYPOINT_THEME_AI_SELECTION");
                    return;
                }
                return;
            case 16:
                r8.Amc(ReplaceTextEvent.A00(str7, (String) null, (String) null));
                r8.Amc(FocusTextEvent.A04);
                m7f.A04.invoke();
                return;
        }
    }
}
