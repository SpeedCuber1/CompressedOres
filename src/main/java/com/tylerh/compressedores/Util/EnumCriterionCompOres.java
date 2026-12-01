package com.tylerh.compressedores.Util;


public enum EnumCriterionCompOres implements IStringSerializable
{
    AMETHYST(0,"amethyst","Amethyst"),
    ANDESITE(1,"andesite","Andesite"),
    BASALT(2,"basalt","Basalt"),
    BLACKSTONE(3,"blackstone","Blackstone"),
    CALCITE(4,"calcite","Calcite"),
    CLAY(5,"clay","Clay"),
    COAL(6,"coal","Coal"),
    COBBLE(7,"cobble","Cobblestone"),
    DEEPSLATE(8,"deepslate","Cobbled Deepslate"),
    DIAMOND(9,"diamond","Diamond"),
    DIORITE(10,"diorite","Diorite"),
    DIRT(11,"dirt","Dirt"),
    EMERALD(12,"emerald","Emerald"),
    END_STONE(13,"end_stone","End Stone"),
    GOLD(14,"gold","Gold"),
    GRANITE(15,"granite","Granite"),
    GRAVEL(16,"gravel","Gravel"),
    IRON(17,"iron","Iron"),
    LAPIS(18,"lapis","Lapis"),
    NETHERRACK(19,"netherrack","Netherrack"),
    QUARTZ(20,"quartz","Quartz"),
    REDSTONE(21,"redstone","Redstone"),
    SAND(22,"sand","Sand"),
    TUFF(23,"tuff","Tuff")
    ;
    private static final EnumCriterionCompOres[] META_LOOKUP = new EnumCriterionCompOres[values().length];
    private final String name;
    private final int meta;
    private final String display;
    EnumCriterionCompOres(int meta,String name,String display)
    {
        this.name = name;
        this.meta = meta;
        this.display = display;
    }
    @Override
    public String getString()
    {
        return this.name;
    }
    public int getMeta()
    {
        return this.meta;
    }
    public String getDisplay()
    {
        return this.display;
    }
    public static EnumCriterionCompOres byMetadata(int meta)
    {
        if (meta < 0 || meta >= META_LOOKUP.length) {
            meta = 0;
        }
        return META_LOOKUP[meta];
    }
    static
    {
        for(EnumCriterionCompOres criterion : values())
        {
            META_LOOKUP[criterion.getMeta()] = criterion;
        }
    }
}
