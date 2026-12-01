package com.tylerh.compressedores.Util;

public enum EnumLevel implements IStringSerializable
{
    COMPRESSED(0, "compressed","Compressed"),
    DOUBLE(1, "double","Double"),
    TRIPLE(2, "triple","Triple"),
    QUADRUPLE(3, "quadruple","Quadruple"),
    QUINTUPLE(4, "quintuple","Quintuple"),
    SEXTUPLE(5, "sextuple","Sextuple"),
    SEPTUPLE(6, "septuple","Septuple"),
    OCTUPLE(7, "octuple","Octuple");

    private static final EnumLevel[] META_LOOKUP = new EnumLevel[values().length];
    private final int meta;
    private final String name;
    private final String display;
    EnumLevel(int meta, String name,String display)
    {
        this.meta = meta;
        this.name = name;
        this.display = display;
    }

    public int getMetadata() {
        return this.meta;
    }

    public static EnumLevel byMetadata(int meta) {
        if (meta < 0 || meta >= META_LOOKUP.length) {
            meta = 0;
        }
        return META_LOOKUP[meta];
    }
    @Override
    public String getString() {
        return this.name;
    }

    static {
        for (EnumLevel level : values()) {
            META_LOOKUP[level.getMetadata()] = level;
        }
    }
    public String getDisplay()
    {
        return this.display;
    }
}
