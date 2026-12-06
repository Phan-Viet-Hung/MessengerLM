package com.facebook.pages.app.clicktomessengerads.messagesuggestion.controller;

import X.18m;
import X.1ki;
import X.1kx;
import X.7iY;
import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MessageSuggestionBarController$inflateMessageSuggestionBarViewIfNecessary$1 extends LinearLayoutManager {
    public final /* synthetic */ 7iY A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MessageSuggestionBarController$inflateMessageSuggestionBarViewIfNecessary$1(Context context, 7iY r2) {
        super(context);
        this.A00 = r2;
    }

    public void A1s(1ki r3, 1kx r4) {
        boolean zA1U = 18m.A1U(r3, r4);
        super.A1s(r3, r4);
        RecyclerView recyclerView = this.A00.A04;
        if (recyclerView != null) {
            recyclerView.A0x(zA1U ? 1 : 0);
        }
    }
}
