package dev.aetheris.module;

import dev.aetheris.module.impl.combat.KillAura;
import dev.aetheris.module.impl.combat.Criticals;
import dev.aetheris.module.impl.combat.Reach;
import dev.aetheris.module.impl.combat.Velocity;
import dev.aetheris.module.impl.combat.AutoTotem;
import dev.aetheris.module.impl.combat.CrystalAura;
import dev.aetheris.module.impl.combat.TriggerBot;
import dev.aetheris.module.impl.combat.HitBoxes;
import dev.aetheris.module.impl.combat.AimAssist;
import dev.aetheris.module.impl.combat.AutoArmor;
import dev.aetheris.module.impl.combat.BowAimbot;
import dev.aetheris.module.impl.combat.AntiBot;
import dev.aetheris.module.impl.movement.Flight;
import dev.aetheris.module.impl.movement.Speed;
import dev.aetheris.module.impl.movement.Sprint;
import dev.aetheris.module.impl.movement.Jesus;
import dev.aetheris.module.impl.movement.NoFall;
import dev.aetheris.module.impl.movement.Step;
import dev.aetheris.module.impl.movement.Spider;
import dev.aetheris.module.impl.movement.Phase;
import dev.aetheris.module.impl.movement.HighJump;
import dev.aetheris.module.impl.movement.LongJump;
import dev.aetheris.module.impl.movement.SafeWalk;
import dev.aetheris.module.impl.movement.AutoWalk;
import dev.aetheris.module.impl.render.ESP;
import dev.aetheris.module.impl.render.Tracers;
import dev.aetheris.module.impl.render.NameTags;
import dev.aetheris.module.impl.render.XRay;
import dev.aetheris.module.impl.render.FullBright;
import dev.aetheris.module.impl.render.ChestESP;
import dev.aetheris.module.impl.render.Freecam;
import dev.aetheris.module.impl.render.Chams;
import dev.aetheris.module.impl.render.NoHurtCam;
import dev.aetheris.module.impl.render.Trajectories;
import dev.aetheris.module.impl.render.Breadcrumbs;
import dev.aetheris.module.impl.render.ViewModel;
import dev.aetheris.module.impl.render.BlockESP;
import dev.aetheris.module.impl.render.TargetHUD;
import dev.aetheris.module.impl.player.FastBreak;
import dev.aetheris.module.impl.player.FastPlace;
import dev.aetheris.module.impl.player.AutoEat;
import dev.aetheris.module.impl.player.Scaffold;
import dev.aetheris.module.impl.player.AntiHunger;
import dev.aetheris.module.impl.player.Blink;
import dev.aetheris.module.impl.player.AutoRespawn;
import dev.aetheris.module.impl.player.AirPlace;
import dev.aetheris.module.impl.player.AntiVoid;
import dev.aetheris.module.impl.player.NoSlow;
import dev.aetheris.module.impl.world.Nuker;
import dev.aetheris.module.impl.world.Timer;
import dev.aetheris.module.impl.world.TimeChanger;
import dev.aetheris.module.impl.world.WeatherControl;
import dev.aetheris.module.impl.world.ChestStealer;
import dev.aetheris.module.impl.world.AutoFarm;
import dev.aetheris.module.impl.world.LiquidInteract;
import dev.aetheris.module.impl.client.ArrayList;
import dev.aetheris.module.impl.client.CoordsHUD;
import dev.aetheris.module.impl.client.BotSpawner;
import dev.aetheris.module.impl.client.Panic;
import dev.aetheris.module.impl.client.FakeLag;
import dev.aetheris.module.impl.client.AutoGG;
import dev.aetheris.module.impl.client.ClickSounds;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class ModuleManager {
    private static final List<Module> MODULES = new ArrayList<>();

    public static void init() {
        MODULES.clear();
        register(new KillAura());
        register(new Criticals());
        register(new Reach());
        register(new Velocity());
        register(new AutoTotem());
        register(new CrystalAura());
        register(new TriggerBot());
        register(new HitBoxes());
        register(new AimAssist());
        register(new AutoArmor());
        register(new BowAimbot());
        register(new AntiBot());
        register(new Flight());
        register(new Speed());
        register(new Sprint());
        register(new Jesus());
        register(new NoFall());
        register(new Step());
        register(new Spider());
        register(new Phase());
        register(new HighJump());
        register(new LongJump());
        register(new SafeWalk());
        register(new AutoWalk());
        register(new ESP());
        register(new Tracers());
        register(new NameTags());
        register(new XRay());
        register(new FullBright());
        register(new ChestESP());
        register(new Freecam());
        register(new Chams());
        register(new NoHurtCam());
        register(new Trajectories());
        register(new Breadcrumbs());
        register(new ViewModel());
        register(new BlockESP());
        register(new TargetHUD());
        register(new FastBreak());
        register(new FastPlace());
        register(new AutoEat());
        register(new Scaffold());
        register(new AntiHunger());
        register(new Blink());
        register(new AutoRespawn());
        register(new AirPlace());
        register(new AntiVoid());
        register(new NoSlow());
        register(new Nuker());
        register(new Timer());
        register(new TimeChanger());
        register(new WeatherControl());
        register(new ChestStealer());
        register(new AutoFarm());
        register(new LiquidInteract());
        register(new ArrayList());
        register(new CoordsHUD());
        register(new BotSpawner());
        register(new Panic());
        register(new FakeLag());
        register(new AutoGG());
        register(new ClickSounds());
    }

    private static void register(Module m) {
        MODULES.add(m);
    }

    public static List<Module> getModules() {
        return Collections.unmodifiableList(MODULES);
    }

    public static List<Module> getByCategory(Category category) {
        return MODULES.stream().filter(m -> m.getCategory() == category).collect(Collectors.toList());
    }

    @SuppressWarnings("unchecked")
    public static <T extends Module> T get(Class<T> clazz) {
        for (Module m : MODULES) {
            if (clazz.isInstance(m)) return (T) m;
        }
        return null;
    }

    public static Module getByName(String name) {
        for (Module m : MODULES) {
            if (m.getName().equalsIgnoreCase(name)) return m;
        }
        return null;
    }

    public static void disableAllCombatAndVisuals() {
        for (Module m : MODULES) {
            if (m.getCategory() != Category.CLIENT) {
                m.setEnabled(false);
            }
        }
    }
}
