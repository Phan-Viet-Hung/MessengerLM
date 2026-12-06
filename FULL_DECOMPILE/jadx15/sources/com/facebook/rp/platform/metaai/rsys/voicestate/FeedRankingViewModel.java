package com.facebook.rp.platform.metaai.rsys.voicestate;

import X.002;
import X.18l;
import X.2n6;
import X.4HW;
import X.7Bt;
import X.csz;
import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class FeedRankingViewModel extends DataClassSuper {

    @SerializedName("ranking_prompt")
    public final String rankingPrompt;

    @SerializedName("search_keywords")
    public final String searchKeywords;

    @SerializedName("should_trigger_feed_refresh")
    public final boolean shouldTriggerFeedRefresh;

    @SerializedName("should_trigger_search")
    public final boolean shouldTriggerSearch;

    public FeedRankingViewModel(boolean z, String str, String str2, boolean z2) {
        csz.A0o(str);
        csz.A0f(str2);
        this.shouldTriggerFeedRefresh = z;
        this.rankingPrompt = str;
        this.searchKeywords = str2;
        this.shouldTriggerSearch = z2;
    }

    public static /* synthetic */ FeedRankingViewModel copy$default(FeedRankingViewModel feedRankingViewModel, boolean z, String str, String str2, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = feedRankingViewModel.shouldTriggerFeedRefresh;
        }
        if ((i & 2) != 0) {
            str = feedRankingViewModel.rankingPrompt;
        }
        if ((i & 4) != 0) {
            str2 = feedRankingViewModel.searchKeywords;
        }
        if ((i & 8) != 0) {
            z2 = feedRankingViewModel.shouldTriggerSearch;
        }
        return feedRankingViewModel.copy(z, str, str2, z2);
    }

    public final boolean component1() {
        return this.shouldTriggerFeedRefresh;
    }

    public final String component2() {
        return this.rankingPrompt;
    }

    public final String component3() {
        return this.searchKeywords;
    }

    public final boolean component4() {
        return this.shouldTriggerSearch;
    }

    public final FeedRankingViewModel copy(boolean z, String str, String str2, boolean z2) {
        csz.A0o(str);
        csz.A0f(str2);
        return new FeedRankingViewModel(z, str, str2, z2);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof FeedRankingViewModel) {
                FeedRankingViewModel feedRankingViewModel = (FeedRankingViewModel) obj;
                if (this.shouldTriggerFeedRefresh != feedRankingViewModel.shouldTriggerFeedRefresh || !csz.areEqual(this.rankingPrompt, feedRankingViewModel.rankingPrompt) || !csz.areEqual(this.searchKeywords, feedRankingViewModel.searchKeywords) || this.shouldTriggerSearch != feedRankingViewModel.shouldTriggerSearch) {
                }
            }
            return false;
        }
        return true;
    }

    public final String getRankingPrompt() {
        return this.rankingPrompt;
    }

    public final String getSearchKeywords() {
        return this.searchKeywords;
    }

    public final boolean getShouldTriggerFeedRefresh() {
        return this.shouldTriggerFeedRefresh;
    }

    public final boolean getShouldTriggerSearch() {
        return this.shouldTriggerSearch;
    }

    public int hashCode() {
        return 2n6.A02(this.shouldTriggerSearch, 002.A06(this.searchKeywords, 002.A06(this.rankingPrompt, 4HW.A0A(this.shouldTriggerFeedRefresh))));
    }

    public String toString() {
        boolean z = this.shouldTriggerFeedRefresh;
        String str = this.rankingPrompt;
        String str2 = this.searchKeywords;
        boolean z2 = this.shouldTriggerSearch;
        StringBuilder sbA0u = 18l.A0u("FeedRankingViewModel(shouldTriggerFeedRefresh=", z);
        sbA0u.append(", rankingPrompt=");
        sbA0u.append(str);
        sbA0u.append(", searchKeywords=");
        sbA0u.append(str2);
        return 7Bt.A0w(", shouldTriggerSearch=", sbA0u, z2);
    }
}
