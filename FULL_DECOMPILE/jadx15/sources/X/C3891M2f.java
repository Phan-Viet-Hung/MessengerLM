package X;

import android.content.Intent;
import android.view.View;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.widget.text.textwithentitiesview.TextWithEntitiesView;

/* JADX INFO: renamed from: X.M2f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3891M2f extends AbstractC1701LAr {
    public final String A00;
    public final /* synthetic */ TextWithEntitiesView A01;

    public C3891M2f(TextWithEntitiesView textWithEntitiesView, String str) {
        this.A01 = textWithEntitiesView;
        this.A00 = str;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [android.view.View, com.facebook.widget.text.textwithentitiesview.TextWithEntitiesView] */
    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        Intent data = new Intent("android.intent.action.VIEW").setData(09E.A04(this.A00));
        ?? r2 = this.A01;
        CallerContext callerContext = TextWithEntitiesView.A07;
        ((08t) r2.A02.get()).A02().A0A(r2.getContext(), data);
    }
}
