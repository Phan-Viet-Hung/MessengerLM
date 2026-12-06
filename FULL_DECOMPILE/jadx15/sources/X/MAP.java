package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MAP {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MAP[] A01;
    public static final MAP A02;

    static {
        MAP map = new MAP("NONE", 0);
        MAP map2 = new MAP("SMOOTH", 1);
        MAP map3 = new MAP("XSMALL", 2);
        MAP map4 = new MAP("SMALL", 3);
        MAP map5 = new MAP("MEDIUM", 4);
        MAP map6 = new MAP("LARGE", 5);
        MAP map7 = new MAP("XLARGE", 6);
        MAP map8 = new MAP("XXLARGE", 7);
        MAP map9 = new MAP("JUMBO", 8);
        MAP map10 = new MAP("FULL", 9);
        MAP map11 = new MAP("NAV_CHIP_RADIUS", 10);
        MAP map12 = new MAP("TAB_BAR_RADIUS", 11);
        MAP map13 = new MAP("SUBNAV_TAB_RADIUS", 12);
        MAP map14 = new MAP("PCT_CHIP_RADIUS", 13);
        A02 = map14;
        MAP map15 = new MAP("BADGE_RADIUS", 14);
        MAP map16 = new MAP("BUTTON_RADIUS", 15);
        MAP map17 = new MAP("ICON_BUTTON_RADIUS", 16);
        MAP map18 = new MAP("REACTION_RADIUS", 17);
        MAP map19 = new MAP("CHIP_RADIUS", 18);
        MAP map20 = new MAP("MEDIA_RADIUS", 19);
        MAP map21 = new MAP("PLATE_RADIUS", 20);
        MAP map22 = new MAP("CARD_SMALL_RADIUS", 21);
        MAP map23 = new MAP("CARD_MEDIUM_RADIUS", 22);
        MAP map24 = new MAP("CARD_LARGE_RADIUS", 23);
        MAP map25 = new MAP("CARD_XLARGE_RADIUS", 24);
        MAP map26 = new MAP("CARD_XXLARGE_RADIUS", 25);
        MAP map27 = new MAP("CARD_JOINT_RADIUS", 26);
        MAP[] mapArr = new MAP[30];
        System.arraycopy(new MAP[]{new MAP("TOAST_RADIUS", 27), new MAP("PROFILE_ADDON_CATEGORY_RADIUS", 28), new MAP("PROGRESS_RADIUS", 29)}, 18m.A1P(new MAP[]{map, map2, map3, map4, map5, map6, map7, map8, map9, map10, map11, map12, map13, map14, map15, map16, map17, map18, map19, map20, map21, map22, map23, map24, map25, map26, map27}, mapArr) ? 1 : 0, mapArr, 27, 3);
        A01 = mapArr;
        A00 = 39G.A00(mapArr);
    }

    public MAP(String str, int i) {
        super(str, i);
    }

    public static MAP valueOf(String str) {
        return (MAP) Enum.valueOf(MAP.class, str);
    }

    public static MAP[] values() {
        return (MAP[]) A01.clone();
    }
}
