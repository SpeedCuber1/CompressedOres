package com.tylerh.compressedores.Data.Lang;

import com.tylerh.compressedores.Util.EnumCriterionCompOres;
import com.tylerh.compressedores.Util.EnumLevel;
import com.tylerh.compressedores.Util.ModInfo;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

public class CompOreLangProvider extends LanguageProvider
{
    public CompOreLangProvider(PackOutput output)
    {
        super(output, ModInfo.MOD_ID,"en_us");
    }

    @Override
    protected void addTranslations()
    {
        addBlocks();
        addAdvancementCreativeTab();
    }
    private void addBlocks()
    {
        for(EnumCriterionCompOres ores : EnumCriterionCompOres.values())
        {
            for(EnumLevel level : EnumLevel.values())
            {
                if(level.getMetadata() == 0)
                {
                    switch (ores.getDisplay())
                    {
                        case "Amethyst" -> {
                            add(ModInfo.amethystBlocks[0],EnumLevel.byMetadata(0).getDisplay() + " " + ores.getDisplay());
                        }
                        case "Andesite" -> {
                            add(ModInfo.andesiteBlocks[0],EnumLevel.byMetadata(0).getDisplay() + " " + ores.getDisplay());
                        }
                        case "Basalt" -> {
                            add(ModInfo.basaltBlocks[0],EnumLevel.byMetadata(0).getDisplay() + " " + ores.getDisplay());
                        }
                        case "Blackstone" -> {
                            add(ModInfo.blackstoneBlocks[0],EnumLevel.byMetadata(0).getDisplay() + " " + ores.getDisplay());
                        }
                        case "Calcite" -> {
                            add(ModInfo.calciteBlocks[0],EnumLevel.byMetadata(0).getDisplay() + " " + ores.getDisplay());
                        }
                        case "Clay" -> {
                            add(ModInfo.clayBlocks[0],EnumLevel.byMetadata(0).getDisplay() + " " + ores.getDisplay());
                        }
                        case "Coal" -> {
                            add(ModInfo.coalBlocks[0],EnumLevel.byMetadata(0).getDisplay() + " " + ores.getDisplay());
                        }
                        case "Cobblestone" -> {
                            add(ModInfo.cobbleBlocks[0],EnumLevel.byMetadata(0).getDisplay() + " " + ores.getDisplay());
                        }
                        case "Deepslate" -> {
                            add(ModInfo.deepslateCobbleBlocks[0],EnumLevel.byMetadata(0).getDisplay() + " Cobbled " + ores.getDisplay());
                        }
                        case "Diamond" -> {
                            add(ModInfo.diamondBlocks[0],EnumLevel.byMetadata(0).getDisplay() + " " + ores.getDisplay());
                        }
                        case "Diorite" -> {
                            add(ModInfo.dioriteBlocks[0],EnumLevel.byMetadata(0).getDisplay() + " " + ores.getDisplay());
                        }
                        case "Dirt" -> {
                            add(ModInfo.dirtBlocks[0],EnumLevel.byMetadata(0).getDisplay() + " " + ores.getDisplay());
                        }
                        case "Emerald" -> {
                            add(ModInfo.emeraldBlocks[0],EnumLevel.byMetadata(0).getDisplay() + " " + ores.getDisplay());
                        }
                        case "End Stone" -> {
                            add(ModInfo.endStoneBlocks[0],EnumLevel.byMetadata(0).getDisplay() + " " + ores.getDisplay());
                        }
                        case "Gold" -> {
                            add(ModInfo.goldBlocks[0],EnumLevel.byMetadata(0).getDisplay() + " " + ores.getDisplay());
                        }
                        case "Granite" -> {
                            add(ModInfo.graniteBlocks[0],EnumLevel.byMetadata(0).getDisplay() + " " + ores.getDisplay());
                        }
                        case "Gravel" -> {
                            add(ModInfo.gravelBlocks[0],EnumLevel.byMetadata(0).getDisplay() + " " + ores.getDisplay());
                        }
                        case "Iron" -> {
                            add(ModInfo.ironBlocks[0],EnumLevel.byMetadata(0).getDisplay() + " " + ores.getDisplay());
                        }
                        case "Lapis" -> {
                            add(ModInfo.lapisBlocks[0],EnumLevel.byMetadata(0).getDisplay() + " " + ores.getDisplay());
                        }
                        case "Netherrack" -> {
                            add(ModInfo.netherrackBlocks[0],EnumLevel.byMetadata(0).getDisplay() + " " + ores.getDisplay());
                        }
                        case "Quartz" -> {
                            add(ModInfo.quartzBlocks[0],EnumLevel.byMetadata(0).getDisplay() + " " + ores.getDisplay());
                        }
                        case "Redstone" -> {
                            add(ModInfo.redstoneBlocks[0],EnumLevel.byMetadata(0).getDisplay() + " " + ores.getDisplay());
                        }
                        case "Sand" -> {
                            add(ModInfo.sandBlocks[0],EnumLevel.byMetadata(0).getDisplay() + " " + ores.getDisplay());
                        }
                        case "Tuff" -> {
                            add(ModInfo.tuffBlocks[0],EnumLevel.byMetadata(0).getDisplay() + " " + ores.getDisplay());
                        }
                    }
                }
                else
                {
                    switch (ores.getDisplay())
                    {
                        case "Amethyst" -> {
                            add(ModInfo.amethystBlocks[level.getMetadata()],EnumLevel.byMetadata(level.getMetadata()).getDisplay() + " Compressed " + ores.getDisplay());
                        }
                        case "Andesite" -> {
                            add(ModInfo.andesiteBlocks[level.getMetadata()],EnumLevel.byMetadata(level.getMetadata()).getDisplay() + " Compressed " + ores.getDisplay());
                        }
                        case "Basalt" -> {
                            add(ModInfo.basaltBlocks[level.getMetadata()],EnumLevel.byMetadata(level.getMetadata()).getDisplay() + " Compressed " + ores.getDisplay());
                        }
                        case "Blackstone" -> {
                            add(ModInfo.blackstoneBlocks[level.getMetadata()],EnumLevel.byMetadata(level.getMetadata()).getDisplay() + " Compressed " + ores.getDisplay());
                        }
                        case "Calcite" -> {
                            add(ModInfo.calciteBlocks[level.getMetadata()],EnumLevel.byMetadata(level.getMetadata()).getDisplay() + " Compressed " + ores.getDisplay());
                        }
                        case "Clay" -> {
                            add(ModInfo.clayBlocks[level.getMetadata()],EnumLevel.byMetadata(level.getMetadata()).getDisplay() + " Compressed " + ores.getDisplay());
                        }
                        case "Coal" -> {
                            add(ModInfo.coalBlocks[level.getMetadata()],EnumLevel.byMetadata(level.getMetadata()).getDisplay() + " Compressed " + ores.getDisplay());
                        }
                        case "Cobblestone" -> {
                            add(ModInfo.cobbleBlocks[level.getMetadata()],EnumLevel.byMetadata(level.getMetadata()).getDisplay() + " Compressed " + ores.getDisplay());
                        }
                        case "Deepslate" -> {
                            add(ModInfo.deepslateCobbleBlocks[level.getMetadata()],EnumLevel.byMetadata(level.getMetadata()).getDisplay() + " Compressed Cobbled " + ores.getDisplay());
                        }
                        case "Diamond" -> {
                            add(ModInfo.diamondBlocks[level.getMetadata()],EnumLevel.byMetadata(level.getMetadata()).getDisplay() + " Compressed " + ores.getDisplay());
                        }
                        case "Diorite" -> {
                            add(ModInfo.dioriteBlocks[level.getMetadata()],EnumLevel.byMetadata(level.getMetadata()).getDisplay() + " Compressed " + ores.getDisplay());
                        }
                        case "Dirt" -> {
                            add(ModInfo.dirtBlocks[level.getMetadata()],EnumLevel.byMetadata(level.getMetadata()).getDisplay() + " Compressed " + ores.getDisplay());
                        }
                        case "Emerald" -> {
                            add(ModInfo.emeraldBlocks[level.getMetadata()],EnumLevel.byMetadata(level.getMetadata()).getDisplay() + " Compressed " + ores.getDisplay());
                        }
                        case "End Stone" -> {
                            add(ModInfo.endStoneBlocks[level.getMetadata()],EnumLevel.byMetadata(level.getMetadata()).getDisplay() + " Compressed " + ores.getDisplay());
                        }
                        case "Gold" -> {
                            add(ModInfo.goldBlocks[level.getMetadata()],EnumLevel.byMetadata(level.getMetadata()).getDisplay() + " Compressed " + ores.getDisplay());
                        }
                        case "Granite" -> {
                            add(ModInfo.graniteBlocks[level.getMetadata()],EnumLevel.byMetadata(level.getMetadata()).getDisplay() + " Compressed " + ores.getDisplay());
                        }
                        case "Gravel" -> {
                            add(ModInfo.gravelBlocks[level.getMetadata()],EnumLevel.byMetadata(level.getMetadata()).getDisplay() + " Compressed " + ores.getDisplay());
                        }
                        case "Iron" -> {
                            add(ModInfo.ironBlocks[level.getMetadata()],EnumLevel.byMetadata(level.getMetadata()).getDisplay() + " Compressed " + ores.getDisplay());
                        }
                        case "Lapis" -> {
                            add(ModInfo.lapisBlocks[level.getMetadata()],EnumLevel.byMetadata(level.getMetadata()).getDisplay() + " Compressed " + ores.getDisplay());
                        }
                        case "Netherrack" -> {
                            add(ModInfo.netherrackBlocks[level.getMetadata()],EnumLevel.byMetadata(level.getMetadata()).getDisplay() + " Compressed " + ores.getDisplay());
                        }
                        case "Quartz" -> {
                            add(ModInfo.quartzBlocks[level.getMetadata()],EnumLevel.byMetadata(level.getMetadata()).getDisplay() + " Compressed " + ores.getDisplay());
                        }
                        case "Redstone" -> {
                            add(ModInfo.redstoneBlocks[level.getMetadata()],EnumLevel.byMetadata(level.getMetadata()).getDisplay() + " Compressed " + ores.getDisplay());
                        }
                        case "Sand" -> {
                            add(ModInfo.sandBlocks[level.getMetadata()],EnumLevel.byMetadata(level.getMetadata()).getDisplay() + " Compressed " + ores.getDisplay());
                        }
                        case "Tuff" -> {
                            add(ModInfo.tuffBlocks[level.getMetadata()],EnumLevel.byMetadata(level.getMetadata()).getDisplay() + " Compressed " + ores.getDisplay());
                        }
                    }
                }
            }
        }
    }
    private void addAdvancementCreativeTab()
    {
        //Advancements
        add("compressedores.root","Compressed Ores");
        add("compressedores.root.desc","Start Collecting Resources");
        add("compressedores.craftcompressed","Small Step of the Journey");
        add("compressedores.craftcompressed.desc","Craft a Compressed Block");
        add("compressedores.craftdouble","Double Down");
        add("compressedores.craftdouble.desc","Reach Compression Level 2");
        add("compressedores.crafttriple","Triple Threat");
        add("compressedores.crafttriple.desc","Reach Compression Level 3");
        add("compressedores.craftquadruple","Quad-Core");
        add("compressedores.craftquadruple.desc","Reach Compression Level 4");
        add("compressedores.craftquintuple","Quintessential Quandary");
        add("compressedores.craftquintuple.desc","Reach Compression Level 5");
        add("compressedores.craftsextuple","Six-Pack");
        add("compressedores.craftsextuple.desc","Reach Compression Level 6");
        add("compressedores.craftseptuple","Seven Really is the Luckiest Number");
        add("compressedores.craftseptuple.desc","Reach Compression Level 7");
        add("compressedores.craftoctuple","Compression Master");
        add("compressedores.craftoctuple.desc","Reach Top Compression Level");
        //Creative Tab
        add("itemgroup.compressedores","Compressed Ores");
    }
}
