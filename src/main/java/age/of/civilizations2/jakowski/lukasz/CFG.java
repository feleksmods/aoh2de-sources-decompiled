package age.of.civilizations2.jakowski.lukasz;

import age.of.civilizations2.jakowski.lukasz.AI.AI;
import age.of.civilizations2.jakowski.lukasz.Civilizations.PeaceT.PeaceTreaty_Data;
import age.of.civilizations2.jakowski.lukasz.Clouds.CloudsManager;
import age.of.civilizations2.jakowski.lukasz.Console.Commands;
import age.of.civilizations2.jakowski.lukasz.Core.Core;
import age.of.civilizations2.jakowski.lukasz.Editor.EditorManager;
import age.of.civilizations2.jakowski.lukasz.Editor.Editors;
import age.of.civilizations2.jakowski.lukasz.Files.FileManager;
import age.of.civilizations2.jakowski.lukasz.Game.GameUpdate;
import age.of.civilizations2.jakowski.lukasz.GameValues.GameValues;
import age.of.civilizations2.jakowski.lukasz.Graphs.Graph_Circle;
import age.of.civilizations2.jakowski.lukasz.Graphs.Graph_CircleDraw;
import age.of.civilizations2.jakowski.lukasz.HistoryLog.HistoryLog_Union;
import age.of.civilizations2.jakowski.lukasz.HistoryLog.HistoryManager;
import age.of.civilizations2.jakowski.lukasz.MapA.BuildingsManager;
import age.of.civilizations2.jakowski.lukasz.MapA.Challenge.ChallengesManager;
import age.of.civilizations2.jakowski.lukasz.MapA.Mode.MapModesManager;
import age.of.civilizations2.jakowski.lukasz.MapA.Plagues.PlagueManager;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_v2;
import age.of.civilizations2.jakowski.lukasz.Menus.Events.Menu_CreateScenario_Events_List;
import age.of.civilizations2.jakowski.lukasz.Menus.Load.Scenario.Menu_LoadScenario;
import age.of.civilizations2.jakowski.lukasz.Menus.NewGame.Menu_CreateNewGame;
import age.of.civilizations2.jakowski.lukasz.Menus.Options.Menu_InGame_Options;
import age.of.civilizations2.jakowski.lukasz.Menus.PeaceTreaty.Menu_PeaceTreaty;
import age.of.civilizations2.jakowski.lukasz.Menus.PeaceTreaty.Response.Menu_PeaceTreaty_Response;
import age.of.civilizations2.jakowski.lukasz.Menus.RandomGame.Menu_RandomGame;
import age.of.civilizations2.jakowski.lukasz.Menus.Rank.Menu_InGameRank;
import age.of.civilizations2.jakowski.lukasz.Menus.Relations.Vassals.Menu_InGame_BecomeVassal;
import age.of.civilizations2.jakowski.lukasz.Menus.Settings.Menu_CreateScenario_Settings;
import age.of.civilizations2.jakowski.lukasz.Menus.TradeRequest.Menu_InGame_TradeRequest_SelectCiv;
import age.of.civilizations2.jakowski.lukasz.Menus.Turn.End.Menu_InGame_EndOfGame;
import age.of.civilizations2.jakowski.lukasz.Menus.Turn.Start.Menu_StartTheGame_Reverse;
import age.of.civilizations2.jakowski.lukasz.Menus.Vassal.Menu_InGame_Tribute;
import age.of.civilizations2.jakowski.lukasz.Menus.Victory.Menu_Victory;
import age.of.civilizations2.jakowski.lukasz.Menus.Wars.Details.Menu_InGame_WarDetails;
import age.of.civilizations2.jakowski.lukasz.Menus.ZRest.Menu_FlagPixel_Color;
import age.of.civilizations2.jakowski.lukasz.Menus.ZRest.Menu_InGame_CivilizationView;
import age.of.civilizations2.jakowski.lukasz.Menus.ZRest.MapModes.Menu_InGame_MapModes;
import age.of.civilizations2.jakowski.lukasz.Menus.Z_Rest.Menu_Games;
import age.of.civilizations2.jakowski.lukasz.Menus.Z_Rest.Menu_InGame_AbandonProvince;
import age.of.civilizations2.jakowski.lukasz.Menus.Z_Rest.Menu_InGame_SelectProvinces;
import age.of.civilizations2.jakowski.lukasz.Menus.Z_Rest2.Happiness.Menu_InGame_View_Happiness;
import age.of.civilizations2.jakowski.lukasz.Messages.Alliance.Become.Message_BecomeVassal;
import age.of.civilizations2.jakowski.lukasz.RegroupArmy.RegroupArmy;
import age.of.civilizations2.jakowski.lukasz.Save.SaveActiveMap_GameData;
import age.of.civilizations2.jakowski.lukasz.Save.SaveGameManager;
import age.of.civilizations2.jakowski.lukasz.Timelapse.TimelapseManager;
import age.of.civilizations2.jakowski.lukasz.Z_Other.AchievementsManager;
import age.of.civilizations2.jakowski.lukasz.Z_Other.DialogType;
import age.of.civilizations2.jakowski.lukasz.Z_Other.TutorialManager;
import age.of.civilizations2.jakowski.lukasz.Z_Other.ST.sUM;
import age.of.civilizations2.jakowski.lukasz.Z_Other.Undo.Undo_AssignProvinceCiv;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Application.ApplicationType;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.Texture.TextureFilter;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator.FreeTypeFontParameter;
import com.badlogic.gdx.math.Matrix4;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.Json;
import com.badlogic.gdx.utils.JsonWriter.OutputType;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamClass;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Random;

public class CFG {
   public static long currentTimeMillis;
   public static boolean LOGs = true;
   public static boolean DEBUG_MODE = false;
   public static String sDEBUG = "#";
   public static boolean LANDSCAPE = true;
   public static int FONT_BOLD = 0;
   public static int FONT_BOLD_SMALL = 1;
   public static int FONT_REGULAR_SMALL = 2;
   public static boolean HIDE_UI = false;
   public static Color sparksColors = new Color(1.0F, 1.0F, 1.0F, 0.25F);
   private static final Color colorLine = new Color(0.5176471F, 0.43529412F, 0.25882354F, 0.55F);
   public static EditorManager editorManager;
   public static final String F_UI_PATH = "UI/";
   public static final String F_GAME_PATH = "game/";
   public static final String F_MAP_PATH = "map/";
   public static final String FILE_MAP_UPDATE_PATH = "update/";
   public static final String FILE_MAP_BACKGROUND_PATH = "backgrounds/";
   public static final String FILE_MAP_CONTINENTS_PATH = "continents/";
   public static final String FILE_MAP_CONTINENTS_PACKGES_PATH = "packges/";
   public static final String FILE_MAP_CONTINENTS_PACKGES_DATA_PATH = "packges_data/";
   public static final String FILE_MAP_REGIONS_PATH = "regions/";
   public static final String FILE_MAP_REGIONS_PACKGES_PATH = "packges/";
   public static final String FILE_MAP_REGIONS_PACKGES_DATA_PATH = "packges_data/";
   public static final String FILE_LANGUAGES_JUST_PATH = "languages/";
   public static final String FILE_LANGUAGES_PATH = "languages/Bundle";
   public static final String FILE_LANGUAGES_CIVS_PATH = "languages/civilizations/Bundle";
   public static final String FILE_LANGUAGES_LOADING_PATH = "languages/loading/Bundle";
   public static final String FILE_MAP_OVERLAYS_PATH = "overlays/";
   public static final String FILE_MAP_OVERLAYS_LOW_PATH = "low/";
   public static final String FILE_MAP_OVERLAYS_HIGH_PATH = "high/";
   public static final String FILE_MAP_OVERLAYS_FILE = "Overlays.json";
   public static final String FILE_GAME_VALUES_PATH = "gameValues/";
   public static final String FILE_BACKGROUND_PATH = "background/";
   public static final String FILE_BACKGROUND_ANIMATED_PATH = "animated/";
   public static final String FILE_RELIGIONS_LIST = "Religions.json";
   public static final String FILE_GFX_RELIGION_PATH = "religion/";
   public static final String FILE_GFX_CLOUDS_PATH = "clouds/";
   public static final String FILE_GAME_SETTINGS = "settings/";
   public static final String FILE_MODS_TURNED_OFF_FILE = "ModsOff.txt";
   public static final String FILE_SETTINGS = "settings/settingsAoH2DE";
   public static final String FILE_SETTINGSJ = "settings/settingsAoH2DE.txt";
   public static final String FILE_SETTINGS_LAST_ACTIVE_MAP = "settings/settings_mapAoH2DE";
   public static final String FILE_CONFIG = "settings/config.txt";
   public static final String FILE_CONFIG_JSON = "Config.json";
   public static final String FILE_IMAGE_NOT_FOUND = "UI/imageNotFound.png";
   public static final String FILE_RANDOM_PATH = "random/";
   public static final String FILE_MODS_PATH = "mods/";
   public static final String FILE_MAP_PROVINCES_IMG = "provinces/";
   public static final String FILE_GAME_LIST = "Age_of_Civilizations";
   public static final String FILE_GAME_LIST2 = "Age_of_History.txt";
   public static final String FILE_GAME_LIST_ACTIVE = "_Active";
   public static final String FILE_AUDIO = "audio/";
   public static final String FILE_MUSIC = "music/";
   public static final String FILE_SOUNDS = "sounds/";
   public static final String FILE_IDEOLOGIES_LIST = "Governments";
   public static final String FILE_AGES_LIST = "Ages";
   public static final String FILE_PLAGUES_LIST = "Diseases";
   public static final String FILE_GAME_FLAGS_EDITOR_PATH = "flags_editor/";
   public static final String FILE_GAME_FLAGS_EDITOR_DIVISIONS_PATH = "divisions/";
   public static final String FILE_GAME_FLAGS_EDITOR_DIVISIONS_LIST = "divisions";
   public static final String FILE_GAME_FLAGS_EDITOR_OVERLAYS_PATH = "overlays/";
   public static final String FILE_GAME_FLAGS_EDITOR_OVERLAYS_LIST = "overlays";
   public static final String FILE_GAME_UNIONS_PATH = "unions/";
   public static final String FILE_GAME_UNIONS_DATA = "data";
   public static final String F_GAME_FORMABLE_PATH = "formableDescription/";
   public static final String FILE_GAME_CIVS_PATH = "civilizations/";
   public static final String FILE_GAME_CIVILIZATIONS_COLORS_PATH = "civilizations_colors/";
   public static final String FILE_GAME_CIVILIZATIONS_FLAGS_DATA_EXTRA_TAG = "_FD";
   public static final String FILE_GAME_CIVILIZATIONS_FLAG_H_EXTRA_TAG = "_FLH.png";
   public static final String FILE_GAME_CIVILIZATIONS_FLAG_EXTRA_TAG = "_FL.png";
   public static final String FILE_GAME_CIVILIZATIONS_EDITOR_NAME = "_NM";
   public static final String FILE_GAME_CIVILIZATIONS_WIKIPEDIA_INFO_PATH = "civilizations_informations/";
   public static final String FILE_PROVINCE_NAME_POINTS = "ProvinceNamePoints.json";
   public static final String FILE_GAME_LEADERS_RANDOM_PATH = "leadersRandom/";
   public static final String FILE_GAME_LEADERS_RANDOM_NAMES_PATH = "names/";
   public static final String FILE_GAME_LEADERS_RANDOM_SURNAMES_PATH = "surnames/";
   public static final String FILE_GAME_LEADERS_PATH = "leaders/";
   public static final String FILE_GAME_LEADERS_IMG_PATH = "leadersIMG/";
   public static final String FILE_GAME_CIVS_EDITOR_PATH = "civilizations_editor/";
   public static final String FILE_GAME_PALLETS_OF_CIVS_COLORS_PATH = "pallets_of_civs_colors/";
   public static final String FILE_GAME_FLAGS_PATH = "flags/";
   public static final String FILE_GAME_FLAGSH_PATH = "flagsH/";
   public static final String FILE_GAME_FLAGSXH_PATH = "flagsXH/";
   public static final String FILE_GAME_SCENARIOS_PTH = "scenarios/";
   public static final String FILE_GAME_SCENARIOS_PROVINCE = "_PD";
   public static final String FILE_GAME_SCENARIOS_HRE = "_HRE";
   public static final String FILE_GAME_SCENARIOS_ARMIES = "_A";
   public static final String FILE_GAME_SAVE_TIMELINE_PATH = "TS/";
   public static final String FILE_GAME_SAVE_TIMELINE_TURNCHANGES_PATH = "TURN/";
   public static final String FILE_GAME_SAVE_TIMELINE = "_T";
   public static final String FILE_GAME_SAVE_TIMELINE_OWNERS = "_O";
   public static final String FILE_GAME_SAVE_TIMELINE_TURN_CHANGES = "_C";
   public static final String FILE_GAME_SAVE_TIMELINE_STATS = "_S";
   public static final String FILE_GAME_SAVE_TIMELINE_STATS_HISTORY = "_HIS";
   public static final String FILE_GAME_SAVE_TIMELINE_STATS_POPULATION = "_POP";
   public static final String FILE_GAME_SAVE_TIMELINE_STATS_ECONOMY = "_ECO";
   public static final String FILE_GAME_SAVE_TIMELINE_STATS_PROVINCES = "_PROV";
   public static final String FILE_GAME_SAVE_TIMELINE_STATS_RANK = "_RANK";
   public static final String FILE_GAME_SAVE_TIMELINE_STATS_TECHNOLOGY = "_TECH";
   public static final String FILE_GAME_ALLIANCE_NAMES_PATH = "alliance_names/";
   public static final String FILE_GAME_DIPLOMACY_COLORS_PATH = "diplomacy_colors/";
   public static final String FILE_GAME_DIPLOMACY_COLORS_PACKAGES_PATH = "packages/";
   public static final String FILE_GAME_LINES_PATH = "lines/";
   public static final String FILE_GAME_RELIGIONS_PATH = "religions/";
   public static final String FILE_GAME_TERRAIN_TYPES_PATH = "terrain_types/";
   public static final String FILE_GAME_SERVICE_RIBBONS_PATH = "service_ribbons/";
   public static final String FILE_GAME_STATISTICS_CIV_PATH = "saves/stats/civ/";
   public static final String FILE_SAVES_PATH = "saves/games/";
   public static final String FILE_SAVES_CHALLENGES_COMPLETED = "ChallengesCompleted.txt";
   public static final String FILE_GAME_SCENARIOS_DIPLOMACY = "_D";
   public static final String FILE_GAME_SCENARIOS_INFO = "_INFO";
   public static final String FILE_GAME_SCENARIOS_PREVIEW = "preview.png";
   public static final String FILE_GAME_SCENARIOS_PREVIEW_SPECIAL = "previewSpecial.png";
   public static final String FILE_GAME_SCENARIOS_EVENTS_IMAGES = "events/";
   public static final String FILE_GAME_SCENARIOS_EVENTSJ = "eventsJ/";
   public static final String FILE_GAME_SCENARIOS_WASTELAND = "_W";
   public static final String FILE_GAME_SCENARIOS_CORES = "_C";
   public static final String FILE_GAME_SCENARIOS_OCCUPIED = "_O";
   public static final String FILE_GAME_SCENARIOS_EVENTS = "_E";
   public static final String F_MAP_CITIES = "cities/";
   public static final String FILE_MAP_CITIES_0_JSON = "cities.json";
   public static final String FILE_MAP_CITIES_1_JSON = "cities_1.json";
   public static final String FILE_MAP_CITIES_2_JSON = "cities_2.json";
   public static final String FILE_MAP_CITIES_3_JSON = "cities_3.json";
   public static final String FILE_MAP_CITIES_4_JSON = "cities_4.json";
   public static final String FILE_MAP_WONDERS = "wonders/";
   public static final String FILE_MAP_WONDERS_IMAGES = "images/";
   public static final String FILE_MAP_WONDERS_JSON = "wonders.json";
   public static final String FILE_MAP_MOUNTAINS_JSON = "mountains.json";
   public static final String FILE_MAP_REGIONS = "regions";
   public static final String FILE_MAP_ICON = "ico.png";
   public static Color colorGradient = new Color(0.09803922F, 0.15686275F, 0.23529412F, 0.4F);
   public static Color colorGradientHover = new Color(0.19607843F, 0.13725491F, 0.11764706F, 0.75F);
   public static int[] rotateXMoveUnits = new int[]{
      0,
      0,
      0,
      1,
      1,
      2,
      2,
      2,
      2,
      2,
      2,
      3,
      3,
      3,
      3,
      4,
      4,
      4,
      4,
      5,
      5,
      5,
      6,
      6,
      7,
      7,
      7,
      7,
      7,
      7,
      8,
      8,
      8,
      8,
      8,
      9,
      9,
      10,
      10,
      10,
      10,
      10,
      10,
      11,
      11,
      11,
      11,
      11,
      11,
      12,
      12,
      12,
      12,
      13,
      13,
      13,
      13,
      13,
      13,
      14,
      14,
      14,
      14,
      14,
      14,
      14,
      14,
      14,
      14,
      14,
      15,
      15,
      15,
      15,
      15,
      15,
      15,
      15,
      16,
      16,
      16,
      16,
      16,
      16,
      16,
      16,
      16,
      16,
      16,
      16,
      16,
      16,
      16,
      16,
      16,
      16,
      16,
      16,
      16,
      16,
      16,
      16,
      16,
      16,
      16,
      16,
      16,
      15,
      15,
      15,
      15,
      15,
      15,
      15,
      15,
      15,
      15,
      15,
      15,
      15,
      15,
      15,
      15,
      14,
      14,
      14,
      14,
      13,
      13,
      13,
      13,
      13,
      13,
      13,
      13,
      13,
      13,
      13,
      12,
      12,
      12,
      12,
      12,
      11,
      11,
      11,
      11,
      10,
      10,
      10,
      10,
      9,
      9,
      9,
      8,
      8,
      8,
      7,
      7,
      7,
      6,
      6,
      6,
      5,
      5,
      5,
      4,
      4,
      4,
      4,
      3,
      3,
      3,
      2,
      2,
      2,
      2,
      2,
      2,
      1,
      1,
      1,
      1,
      0,
      0,
      -1,
      -1,
      -1,
      -2,
      -2,
      -2,
      -3,
      -3,
      -3,
      -4,
      -4,
      -4,
      -5,
      -5,
      -5,
      -5,
      -5,
      -6,
      -6,
      -6,
      -7,
      -7,
      -7,
      -7,
      -8,
      -8,
      -8,
      -8,
      -8,
      -8,
      -8,
      -8,
      -9,
      -9,
      -9,
      -10,
      -10,
      -11,
      -11,
      -11,
      -11,
      -12,
      -12,
      -12,
      -13,
      -13,
      -13,
      -13,
      -13,
      -13,
      -13,
      -14,
      -14,
      -14,
      -14,
      -14,
      -14,
      -14,
      -14,
      -15,
      -15,
      -15,
      -15,
      -15,
      -15,
      -15,
      -15,
      -15,
      -15,
      -15,
      -15,
      -15,
      -15,
      -15,
      -15,
      -15,
      -16,
      -16,
      -16,
      -16,
      -16,
      -16,
      -16,
      -16,
      -16,
      -16,
      -16,
      -16,
      -16,
      -16,
      -16,
      -16,
      -16,
      -16,
      -16,
      -16,
      -16,
      -16,
      -16,
      -16,
      -15,
      -15,
      -15,
      -15,
      -15,
      -15,
      -15,
      -15,
      -15,
      -15,
      -15,
      -15,
      -15,
      -15,
      -15,
      -14,
      -14,
      -14,
      -14,
      -14,
      -14,
      -13,
      -13,
      -13,
      -13,
      -13,
      -13,
      -13,
      -11,
      -11,
      -11,
      -11,
      -11,
      -11,
      -11,
      -11,
      -10,
      -10,
      -10,
      -10,
      -9,
      -9,
      -9,
      -9,
      -8,
      -8,
      -8,
      -8,
      -7,
      -7,
      -7,
      -7,
      -7,
      -7,
      -6,
      -6,
      -6,
      -5,
      -5,
      -5,
      -5,
      -5,
      -4,
      -4,
      -4,
      -3,
      -3,
      -2,
      -2,
      -1,
      -1,
      -1,
      -1,
      -1,
      0,
      0
   };
   public static int[] rotateYMoveUnits = new int[]{
      -16,
      -16,
      -16,
      -16,
      -16,
      -16,
      -16,
      -16,
      -16,
      -16,
      -16,
      -16,
      -16,
      -16,
      -16,
      -16,
      -16,
      -16,
      -16,
      -16,
      -16,
      -16,
      -16,
      -16,
      -17,
      -17,
      -17,
      -17,
      -17,
      -17,
      -18,
      -18,
      -18,
      -18,
      -18,
      -18,
      -18,
      -19,
      -19,
      -19,
      -19,
      -19,
      -19,
      -20,
      -20,
      -20,
      -20,
      -20,
      -20,
      -21,
      -21,
      -21,
      -21,
      -22,
      -22,
      -22,
      -22,
      -22,
      -22,
      -23,
      -23,
      -23,
      -23,
      -24,
      -24,
      -24,
      -24,
      -25,
      -25,
      -25,
      -25,
      -26,
      -26,
      -26,
      -27,
      -27,
      -27,
      -27,
      -28,
      -28,
      -28,
      -29,
      -29,
      -29,
      -29,
      -30,
      -30,
      -30,
      -31,
      -32,
      -32,
      -32,
      -32,
      -32,
      -32,
      -32,
      -33,
      -33,
      -34,
      -34,
      -34,
      -34,
      -34,
      -34,
      -34,
      -35,
      -36,
      -36,
      -36,
      -36,
      -36,
      -36,
      -37,
      -37,
      -37,
      -37,
      -37,
      -39,
      -39,
      -39,
      -39,
      -39,
      -39,
      -40,
      -40,
      -40,
      -40,
      -41,
      -41,
      -41,
      -42,
      -42,
      -43,
      -43,
      -43,
      -43,
      -43,
      -43,
      -44,
      -44,
      -44,
      -44,
      -44,
      -45,
      -45,
      -45,
      -45,
      -45,
      -45,
      -45,
      -45,
      -46,
      -46,
      -46,
      -46,
      -46,
      -46,
      -46,
      -46,
      -46,
      -47,
      -47,
      -47,
      -47,
      -47,
      -47,
      -47,
      -47,
      -47,
      -47,
      -47,
      -47,
      -47,
      -47,
      -47,
      -47,
      -47,
      -47,
      -48,
      -48,
      -48,
      -48,
      -48,
      -48,
      -48,
      -48,
      -48,
      -48,
      -48,
      -48,
      -48,
      -48,
      -48,
      -48,
      -48,
      -48,
      -48,
      -47,
      -47,
      -47,
      -47,
      -47,
      -47,
      -47,
      -47,
      -46,
      -46,
      -46,
      -46,
      -46,
      -46,
      -46,
      -46,
      -45,
      -45,
      -45,
      -45,
      -45,
      -45,
      -45,
      -44,
      -44,
      -43,
      -43,
      -43,
      -43,
      -42,
      -42,
      -42,
      -41,
      -41,
      -41,
      -41,
      -41,
      -41,
      -41,
      -40,
      -40,
      -40,
      -40,
      -40,
      -40,
      -40,
      -40,
      -39,
      -39,
      -39,
      -39,
      -37,
      -37,
      -37,
      -37,
      -36,
      -36,
      -36,
      -36,
      -35,
      -35,
      -35,
      -34,
      -34,
      -34,
      -34,
      -34,
      -33,
      -33,
      -33,
      -33,
      -32,
      -32,
      -32,
      -32,
      -31,
      -31,
      -30,
      -30,
      -30,
      -30,
      -29,
      -29,
      -29,
      -28,
      -28,
      -28,
      -27,
      -27,
      -27,
      -26,
      -26,
      -26,
      -26,
      -25,
      -25,
      -25,
      -25,
      -25,
      -25,
      -24,
      -24,
      -24,
      -24,
      -24,
      -24,
      -23,
      -23,
      -23,
      -23,
      -23,
      -23,
      -23,
      -23,
      -22,
      -22,
      -20,
      -20,
      -20,
      -20,
      -20,
      -20,
      -20,
      -20,
      -19,
      -19,
      -19,
      -19,
      -19,
      -19,
      -19,
      -19,
      -18,
      -18,
      -18,
      -18,
      -18,
      -18,
      -18,
      -18,
      -18,
      -18,
      -18,
      -18,
      -18,
      -18,
      -17,
      -17,
      -17,
      -17,
      -16,
      -16,
      -16,
      -16,
      -16,
      -16,
      -16,
      -16,
      -16,
      -16,
      -16,
      -16,
      -16,
      -16
   };
   public static int[] rotateXMoveUnits_64 = new int[]{
      0,
      0,
      0,
      1,
      2,
      3,
      3,
      3,
      4,
      4,
      4,
      5,
      5,
      6,
      6,
      7,
      7,
      8,
      8,
      9,
      9,
      10,
      11,
      12,
      13,
      13,
      13,
      14,
      14,
      14,
      15,
      15,
      16,
      16,
      17,
      17,
      18,
      19,
      19,
      19,
      20,
      20,
      20,
      21,
      21,
      21,
      22,
      22,
      22,
      23,
      23,
      24,
      24,
      25,
      25,
      25,
      26,
      26,
      26,
      27,
      27,
      27,
      27,
      27,
      28,
      28,
      28,
      28,
      28,
      28,
      29,
      29,
      29,
      29,
      30,
      30,
      30,
      30,
      31,
      31,
      31,
      31,
      31,
      31,
      31,
      31,
      32,
      32,
      32,
      32,
      32,
      32,
      32,
      32,
      32,
      32,
      32,
      32,
      32,
      31,
      31,
      31,
      31,
      31,
      31,
      31,
      31,
      30,
      30,
      30,
      30,
      30,
      30,
      30,
      30,
      30,
      29,
      29,
      29,
      29,
      29,
      29,
      29,
      28,
      28,
      27,
      27,
      26,
      26,
      26,
      26,
      26,
      26,
      25,
      25,
      25,
      25,
      24,
      24,
      24,
      23,
      23,
      23,
      22,
      22,
      21,
      21,
      20,
      20,
      19,
      19,
      18,
      18,
      17,
      16,
      16,
      15,
      14,
      14,
      13,
      12,
      12,
      11,
      10,
      10,
      9,
      8,
      8,
      7,
      7,
      6,
      6,
      5,
      5,
      4,
      4,
      4,
      3,
      3,
      2,
      2,
      1,
      1,
      0,
      0,
      -1,
      -1,
      -2,
      -3,
      -3,
      -4,
      -5,
      -5,
      -6,
      -7,
      -7,
      -8,
      -9,
      -9,
      -9,
      -10,
      -10,
      -11,
      -12,
      -12,
      -13,
      -13,
      -14,
      -14,
      -15,
      -15,
      -15,
      -15,
      -16,
      -16,
      -16,
      -16,
      -17,
      -18,
      -18,
      -19,
      -20,
      -21,
      -21,
      -22,
      -22,
      -23,
      -23,
      -24,
      -25,
      -25,
      -25,
      -26,
      -26,
      -26,
      -26,
      -27,
      -27,
      -27,
      -28,
      -28,
      -28,
      -28,
      -28,
      -29,
      -29,
      -29,
      -29,
      -30,
      -30,
      -30,
      -30,
      -30,
      -30,
      -30,
      -30,
      -30,
      -30,
      -31,
      -31,
      -31,
      -31,
      -31,
      -31,
      -31,
      -32,
      -32,
      -32,
      -32,
      -32,
      -32,
      -32,
      -32,
      -32,
      -32,
      -32,
      -32,
      -31,
      -31,
      -31,
      -31,
      -31,
      -31,
      -31,
      -31,
      -30,
      -30,
      -30,
      -30,
      -30,
      -30,
      -30,
      -30,
      -29,
      -29,
      -29,
      -29,
      -29,
      -29,
      -29,
      -28,
      -28,
      -28,
      -27,
      -27,
      -27,
      -26,
      -26,
      -25,
      -25,
      -24,
      -24,
      -23,
      -23,
      -22,
      -22,
      -22,
      -22,
      -21,
      -21,
      -21,
      -20,
      -20,
      -19,
      -19,
      -18,
      -18,
      -17,
      -17,
      -16,
      -16,
      -15,
      -15,
      -14,
      -14,
      -14,
      -13,
      -13,
      -13,
      -12,
      -12,
      -11,
      -10,
      -10,
      -10,
      -9,
      -9,
      -8,
      -8,
      -7,
      -6,
      -5,
      -4,
      -3,
      -2,
      -2,
      -1,
      -1,
      -2,
      0,
      0
   };
   public static int[] rotateYMoveUnits_64 = new int[]{
      -32,
      -32,
      -32,
      -32,
      -32,
      -32,
      -32,
      -32,
      -32,
      -32,
      -32,
      -32,
      -32,
      -32,
      -32,
      -32,
      -32,
      -32,
      -32,
      -32,
      -32,
      -32,
      -32,
      -32,
      -34,
      -34,
      -34,
      -34,
      -34,
      -34,
      -36,
      -36,
      -36,
      -36,
      -36,
      -36,
      -36,
      -38,
      -38,
      -38,
      -38,
      -38,
      -38,
      -40,
      -40,
      -40,
      -40,
      -40,
      -40,
      -42,
      -42,
      -42,
      -42,
      -44,
      -44,
      -44,
      -44,
      -44,
      -44,
      -46,
      -46,
      -46,
      -46,
      -48,
      -48,
      -48,
      -48,
      -50,
      -50,
      -50,
      -50,
      -52,
      -52,
      -52,
      -54,
      -54,
      -54,
      -54,
      -56,
      -56,
      -56,
      -58,
      -58,
      -58,
      -58,
      -60,
      -60,
      -60,
      -62,
      -64,
      -64,
      -64,
      -64,
      -64,
      -64,
      -64,
      -66,
      -66,
      -68,
      -68,
      -68,
      -68,
      -68,
      -68,
      -68,
      -70,
      -72,
      -72,
      -72,
      -72,
      -72,
      -72,
      -74,
      -74,
      -74,
      -74,
      -74,
      -78,
      -78,
      -78,
      -78,
      -78,
      -78,
      -80,
      -80,
      -80,
      -80,
      -82,
      -82,
      -82,
      -84,
      -84,
      -86,
      -86,
      -86,
      -86,
      -86,
      -86,
      -88,
      -88,
      -88,
      -88,
      -88,
      -90,
      -90,
      -90,
      -90,
      -90,
      -90,
      -90,
      -90,
      -92,
      -92,
      -92,
      -92,
      -92,
      -92,
      -92,
      -92,
      -92,
      -94,
      -94,
      -94,
      -94,
      -94,
      -94,
      -94,
      -94,
      -94,
      -94,
      -94,
      -94,
      -94,
      -94,
      -94,
      -94,
      -94,
      -94,
      -96,
      -96,
      -96,
      -96,
      -96,
      -96,
      -96,
      -96,
      -96,
      -96,
      -96,
      -96,
      -96,
      -96,
      -96,
      -96,
      -96,
      -96,
      -96,
      -94,
      -94,
      -94,
      -94,
      -94,
      -94,
      -94,
      -94,
      -92,
      -92,
      -92,
      -92,
      -92,
      -92,
      -92,
      -92,
      -90,
      -90,
      -90,
      -90,
      -90,
      -90,
      -90,
      -88,
      -88,
      -86,
      -86,
      -86,
      -86,
      -84,
      -84,
      -84,
      -82,
      -82,
      -82,
      -82,
      -82,
      -82,
      -82,
      -80,
      -80,
      -80,
      -80,
      -80,
      -80,
      -80,
      -80,
      -78,
      -78,
      -78,
      -78,
      -74,
      -74,
      -74,
      -74,
      -72,
      -72,
      -72,
      -72,
      -70,
      -70,
      -70,
      -68,
      -68,
      -68,
      -68,
      -68,
      -66,
      -66,
      -66,
      -66,
      -64,
      -64,
      -64,
      -64,
      -62,
      -62,
      -60,
      -60,
      -60,
      -60,
      -58,
      -58,
      -58,
      -56,
      -56,
      -56,
      -54,
      -54,
      -54,
      -52,
      -52,
      -52,
      -52,
      -50,
      -50,
      -50,
      -50,
      -50,
      -50,
      -48,
      -48,
      -48,
      -48,
      -48,
      -48,
      -46,
      -46,
      -46,
      -46,
      -46,
      -46,
      -46,
      -46,
      -44,
      -44,
      -40,
      -40,
      -40,
      -40,
      -40,
      -40,
      -40,
      -40,
      -38,
      -38,
      -38,
      -38,
      -38,
      -38,
      -38,
      -38,
      -36,
      -36,
      -36,
      -36,
      -36,
      -36,
      -36,
      -36,
      -36,
      -36,
      -36,
      -36,
      -36,
      -36,
      -34,
      -34,
      -34,
      -34,
      -32,
      -32,
      -32,
      -32,
      -32,
      -32,
      -32,
      -32,
      -32,
      -32,
      -32,
      -32,
      -32,
      -32
   };
   public static final float GRAPH_DESC_TEXT_SCALE = 0.7F;
   public static final float GRAPH_DESC_TEXT_SCALE2 = 0.8F;
   public static final float PROVINCE_ALPHA_POPULATION = 0.5F;
   public static Color[] COLOR_POP_GRADIENT = new Color[]{
      new Color(0.8627451F, 0.93333334F, 0.78039217F, 0.5F),
      new Color(0.8F, 0.92941177F, 0.7372549F, 0.5F),
      new Color(0.6901961F, 0.89411765F, 0.59607846F, 0.5F),
      new Color(0.6117647F, 0.8666667F, 0.49019608F, 0.5F),
      new Color(0.5647059F, 0.87058824F, 0.3137255F, 0.5F),
      new Color(0.41568628F, 0.7921569F, 0.23529412F, 0.5F),
      new Color(0.37254903F, 0.7294118F, 0.19607843F, 0.5F),
      new Color(0.30588236F, 0.6039216F, 0.16078432F, 0.5F),
      new Color(0.2509804F, 0.49019608F, 0.13333334F, 0.5F),
      new Color(0.20392157F, 0.4F, 0.10980392F, 0.5F),
      new Color(0.14509805F, 0.28627452F, 0.078431375F, 0.5F)
   };
   public static Color[] COLOR_WAR_DEATHS = new Color[]{
      new Color(1.0F, 0.9019608F, 0.9019608F, 0.5F),
      new Color(1.0F, 0.8F, 0.8F, 0.5F),
      new Color(1.0F, 0.69803923F, 0.69803923F, 0.5F),
      new Color(1.0F, 0.6F, 0.6F, 0.5F),
      new Color(1.0F, 0.47058824F, 0.47058824F, 0.5F),
      new Color(0.9411765F, 0.3529412F, 0.3529412F, 0.5F),
      new Color(0.8627451F, 0.25490198F, 0.25490198F, 0.5F),
      new Color(0.7647059F, 0.1764706F, 0.1764706F, 0.5F),
      new Color(0.64705884F, 0.11764706F, 0.11764706F, 0.5F),
      new Color(0.50980395F, 0.078431375F, 0.078431375F, 0.5F),
      new Color(0.37254903F, 0.039215688F, 0.039215688F, 0.5F)
   };
   public static Color[] COLOR_POP_RED = new Color[]{
      new Color(1.0F, 0.8627451F, 0.8627451F, 0.5F),
      new Color(1.0F, 0.78431374F, 0.78431374F, 0.5F),
      new Color(1.0F, 0.6666667F, 0.6666667F, 0.5F),
      new Color(1.0F, 0.54901963F, 0.54901963F, 0.5F),
      new Color(1.0F, 0.43137255F, 0.43137255F, 0.5F),
      new Color(0.9019608F, 0.3137255F, 0.3137255F, 0.5F),
      new Color(0.8235294F, 0.23529412F, 0.23529412F, 0.5F),
      new Color(0.7058824F, 0.15686275F, 0.15686275F, 0.5F),
      new Color(0.54901963F, 0.11764706F, 0.11764706F, 0.5F),
      new Color(0.39215687F, 0.078431375F, 0.078431375F, 0.5F),
      new Color(0.27450982F, 0.039215688F, 0.039215688F, 0.5F)
   };
   public static final String WWW_WIKI = "https://en.wikipedia.org/wiki/";
   public static final String WWW_LUKASZJAKOWSKI = "http://lukaszjakowski.pl";
   public static final String WWW_AOC_FACEBOOK = "https://www.facebook.com/AgeofCivilizationsJakowski/";
   public static int GAMEWIDTH = 1;
   public static int GAMEHEIGHT = 1;
   public static int iNumOfFPS = 60;
   public static final int MIN_NUM_OF_FPS = 22;
   public static final Color BG_COLOR = new Color(0.0F, 0.0F, 0.0F, 1.0F);
   public static final Color COLOR_MINIMAP_BORDER = new Color(0.251F, 0.192F, 0.09F, 1.0F);
   public static PalletOfCivsColors_Data editorPalletOfCivsColors_Data;
   public static Terrain_GameData3 editorTerrain_Data2;
   public static float GUI_SCALE = 1.0F;
   public static float DENSITY = 1.0F;
   public static boolean XHDPI = false;
   public static boolean XXHDPI = false;
   public static boolean XXXHDPI = false;
   public static CloudsManager cloudsAnimation = new CloudsManager();
   public static int NUM_OF_PROVINCES_IN_VIEW = 0;
   public static int NUM_OF_SEA_PROVINCES_IN_VIEW = 0;
   public static int NUM_OF_WASTELAND_PROVINCES_IN_VIEW = 0;
   public static int NUM_OF_REGIONS_IN_VIEW = 0;
   public static HashMap<String, Long> PROVINCE_BORDER_ANIMATION_TIME;
   public static SettingsGD settingsGD = new SettingsGD();
   public static int PADD = 5;
   public static int BUTTON_H = 68;
   public static int BUTTON_W = 90;
   public static int PREVIEW_HEIGHT = 194;
   public static final int RESIZE_PADDING_XY = 6;
   public static int CIV_COLOR_W = 3;
   public static int CIV_NAME_BG_EXTRA_WIDTH = 8;
   public static int CIV_NAME_BG_EXTRA_HEIGHT = 5;
   public static int OUDH = -1;
   public static List<Integer> LPHE = new ArrayList<>();
   public static int CIV_NAME_BG_EXTRA_WIDTH_ARMY = 6;
   public static int CIV_NAME_BG_EXTRA_HEIGHT_ARMY = 4;
   public static int ARMY_BG_EXTRA_WIDTH = 3;
   public static int ARMY_BG_EXTRA_HEIGHT = 2;
   public static int ARMY_FLAG_PADDING_X = 3;
   public static int ARMY_FLAG_PADDING_Y = 2;
   public static int ARMY_FLAG_WIDTH = 20;
   public static int ARMY_FLAG_HEIGHT = 10;
   public static final Color COLOR_RESEARCH = new Color(0.4F, 0.6F, 0.8F, 1.0F);
   public static Color COLOR_DEVELOPMENT = new Color(0.19607843F, 0.19607843F, 0.39215687F, 1.0F);
   public static Color COLOR_POPULATION = new Color(0.23529412F, 0.47058824F, 0.2509804F, 1.0F);
   public static Color COLOR_POPULATION_HOVER = new Color(0.595F, 0.743F, 0.427F, 1.0F);
   public static Color COLOR_POPULATION_ACTIVE = new Color(0.4F, 0.51F, 0.3F, 1.0F);
   public static Color COLOR_POPULATION_GROWTHRATE_MIN = new Color(0.17254902F, 0.67058825F, 0.19607843F, 1.0F);
   public static Color COLOR_POPULATION_GROWTHRATE_MAX = new Color(0.16862746F, 0.44313726F, 0.20784314F, 1.0F);
   public static final float PROVINCE_ALPHA_HAPPINESS = 0.5F;
   public static Color COLOR_HAPPINESS_MIN = new Color(0.7411765F, 0.19215687F, 0.30588236F, 1.0F);
   public static Color COLOR_HAPPINESS_MAX = new Color(0.9843137F, 0.9843137F, 0.019607844F, 1.0F);
   public static final Color COLOR_RECRUITABLE_MIN = new Color(1.0F, 1.0F, 1.0F, 1.0F);
   public static final Color COLOR_RECRUITABLE_MAX = new Color(0.11764706F, 0.13725491F, 0.29411766F, 1.0F);
   public static Color COLOR_REVOLUTION_MIN = new Color(0.8235294F, 0.5882353F, 0.29411766F, 1.0F);
   public static Color COLOR_REVOLUTION_MIN_0 = new Color(0.09019608F, 0.39215687F, 0.078431375F, 0.25F);
   public static Color COLOR_REVOLUTION_MAX = new Color(0.50980395F, 0.13725491F, 0.078431375F, 1.0F);
   public static Color COLOR_PROVINCE_STABILITY_MIN = new Color(0.5686275F, 0.13725491F, 0.09803922F, 1.0F);
   public static Color COLOR_TEXT_PROVINCE_STABILITY_MIN_0 = new Color(0.09019608F, 0.39215687F, 0.078431375F, 0.25F);
   public static Color COLOR_PROVINCE_STABILITY_MAX = new Color(0.23529412F, 0.49019608F, 0.11764706F, 1.0F);
   public static final Color COLOR_DISTANCE_MIN = new Color(0.8627451F, 0.84313726F, 0.1764706F, 1.0F);
   public static final Color COLOR_DISTANCE_MAX = new Color(0.43137255F, 0.09803922F, 0.09803922F, 1.0F);
   public static final Color COLOR_TEXT_HAPPINESS_HOVER = new Color(0.99607843F, 0.5137255F, 0.007843138F, 1.0F);
   public static final Color COLOR_TEXT_HAPPINESS_ACTIVE = new Color(0.9843137F, 0.6901961F, 0.003921569F, 1.0F);
   public static final Color COLOR_TEXT_CHECKBOX_TRUE = new Color(0.55F, 0.8F, 0.0F, 0.25F);
   public static final Color COLOR_TEXT_CHECKBOX_FALSE = new Color(0.8F, 0.137F, 0.0F, 0.25F);
   public static Color COLOR_ECONOMY = new Color(0.776F, 0.518F, 0.227F, 1.0F);
   public static Color COLOR_ECONOMY_HOVER = new Color(0.708F, 0.448F, 0.173F, 1.0F);
   public static Color COLOR_ECONOMY_ACTIVE = new Color(0.552F, 0.36F, 0.141F, 1.0F);
   public static Color COLOR_TECHNOLOGY = new Color(0.8F, 0.8F, 0.8F, 1.0F);
   public static Color COLOR_TEXT_CIV_INFO = new Color(0.40392157F, 0.41960785F, 0.43137255F, 1.0F);
   public static final Color COLOR_TEXT_CIV_INFO_HOVER = new Color(0.575F, 0.575F, 0.575F, 1.0F);
   public static final Color COLOR_TEXT_CIV_INFO_ACTIVE = new Color(0.66F, 0.66F, 0.66F, 1.0F);
   public static final Color COLOR_TEXT_CIV_INFO_TITLE = new Color(0.6862745F, 0.6862745F, 0.6862745F, 1.0F);
   public static final Color COLOR_TEXT_TOP_VIEWS = new Color(0.37254903F, 0.37254903F, 0.37254903F, 1.0F);
   public static final Color COLOR_TEXT_TOP_VIEWS_HOVER = new Color(0.44705883F, 0.4509804F, 0.45490196F, 1.0F);
   public static final Color COLOR_TEXT_TOP_VIEWS_ACTIVE = new Color(0.85490197F, 0.7490196F, 0.36862746F, 1.0F);
   public static final Color COLOR_TEXT_TOP_VIEWS_NOT_CLICKABLE = new Color(0.18431373F, 0.19215687F, 0.20784314F, 0.7F);
   public static final Color COLOR_COLOR_PICKER_RGB_BG = new Color(0.047058824F, 0.0627451F, 0.078431375F, 0.55F);
   public static final Color COLOR_LOADING_SPLIT_ACTIVE = new Color(0.96862745F, 0.76862746F, 0.41960785F, 0.65F);
   public static final Color COLOR_LOADING_SPLIT = new Color(0.77254903F, 0.6117647F, 0.2627451F, 0.35F);
   public static Color COLOR_NEW_GAME_EDGE_LINE = new Color(0.1882353F, 0.18431373F, 0.16862746F, 1.0F);
   public static Color COLOR_FLAG_FRAME = new Color(0.1882353F, 0.18431373F, 0.16862746F, 1.0F);
   public static Color COLOR_NEW_GAME_EDGE_LINE2 = new Color(0.3882353F, 0.34117648F, 0.19607843F, 1.0F);
   public static final Color COLOR_TEXT_CIV_NAME = new Color(0.985F, 0.985F, 0.985F, 1.0F);
   public static final Color COLOR_TEXT_CIV_NAME_HOVERED = new Color(0.784F, 0.784F, 0.784F, 1.0F);
   public static final Color COLOR_TEXT_CIV_NAME_ACTIVE = new Color(0.725F, 0.725F, 0.725F, 1.0F);
   public static final Color COLOR_TEXT_RANK = new Color(0.819F, 0.819F, 0.819F, 1.0F);
   public static final Color COLOR_TEXT_RANK_HOVER = new Color(0.628F, 0.628F, 0.645F, 1.0F);
   public static final Color COLOR_TEXT_RANK_ACTIVE = new Color(0.584F, 0.584F, 0.599F, 1.0F);
   public static final Color COLOR_SLIDER_LEFT_BG = new Color(0.11764706F, 0.13725491F, 0.23529412F, 1.0F);
   public static final Color COLOR_SLIDER_RIGHT_BG = new Color(0.98039216F, 0.98039216F, 0.98039216F, 1.0F);
   public static final Color COLOR_SLIDER_LEFT_BG2 = new Color(0.078431375F, 0.23529412F, 0.039215688F, 1.0F);
   public static final Color COLOR_SLIDER_LEFT_BG3 = new Color(0.29411766F, 0.09803922F, 0.13725491F, 1.0F);
   public static final Color COLOR_SLIDER_LEFT_INSTANTLY = new Color(0.09803922F, 0.23529412F, 0.15686275F, 1.0F);
   public static Color COLOR_CREATE_NEW_GAME_BOX_PLAYERS = new Color(0.4509804F, 0.32941177F, 0.10980392F, 1.0F);
   public static Color COLOR_GRADIENT_DARK_BLUE = new Color(0.05490196F, 0.07058824F, 0.10980392F, 0.75F);
   public static Color COLOR_GRADIENT_LIGHTER_DARK_BLUE = new Color(0.043137256F, 0.101960786F, 0.15686275F, 0.75F);
   public static Color COLOR_GRADIENT_DIPLOMACY = new Color(0.13333334F, 0.18039216F, 0.25490198F, 0.75F);
   public static Color COLOR_NEGATIVE_1 = new Color(0.98039216F, 0.15686275F, 0.15686275F, 1.0F);
   public static Color COLOR_NEGATIVE_2 = new Color(0.7490196F, 0.18431373F, 0.14117648F, 1.0F);
   public static final Color COLOR_NEGATIVE_HOVER = new Color(0.70980394F, 0.17254902F, 0.1254902F, 1.0F);
   public static final Color COLOR_NEGATIVE_ACTIVE = new Color(0.6509804F, 0.14117648F, 0.09411765F, 1.0F);
   public static Color COLOR_NEUTRAL = new Color(0.8F, 0.8F, 0.8F, 1.0F);
   public static Color COLOR_NEUTRAL2 = new Color(0.8627451F, 0.78431374F, 0.27450982F, 1.0F);
   public static Color COLOR_POSITIVE = new Color(0.007843138F, 0.5176471F, 0.011764706F, 1.0F);
   public static final Color COLOR_POSITIVE_HOVER = new Color(0.003921569F, 0.4509804F, 0.007843138F, 1.0F);
   public static final Color COLOR_POSITIVE_ACTIVE = new Color(0.003921569F, 0.4F, 0.007843138F, 1.0F);
   public static final Color COLOR_POSITIVE_BUILT = new Color(0.13333334F, 0.54509807F, 0.13333334F, 1.0F);
   public static final Color COLOR_FREE_MOVE = new Color(0.8980392F, 0.9254902F, 0.02745098F, 1.0F);
   public static final Color COLOR_FREE_MOVE_ACTIVE = new Color(0.6745098F, 0.68235296F, 0.007843138F, 1.0F);
   public static final Color COLOR_FREE_MOVE_HOVER = new Color(0.7607843F, 0.7764706F, 0.015686275F, 1.0F);
   public static Color COLOR_PROVINCE_VALUE = new Color(0.784F, 0.588F, 0.196F, 1.0F);
   public static Color COLOR_PROVINCE_VALUE_HOVER = new Color(0.668F, 0.473F, 0.152F, 1.0F);
   public static Color COLOR_PROVINCE_VALUE_ACTIVE = new Color(0.605F, 0.414F, 0.132F, 1.0F);
   public static final Color COLOR_TEXT_GREEN = new Color(0.173F, 0.671F, 0.196F, 1.0F);
   public static final Color COLOR_TEXT_CNG_TOP_SCENARIO_NAME = new Color(0.9F, 0.9F, 0.9F, 1.0F);
   public static final Color COLOR_TEXT_CNG_TOP_SCENARIO_NAME_HOVER = new Color(0.78F, 0.78F, 0.78F, 1.0F);
   public static final Color COLOR_TEXT_CNG_TOP_SCENARIO_INFO = new Color(0.56F, 0.56F, 0.56F, 1.0F);
   public static Color COLOR_TEXT_GRAY_NS = new Color(0.7372549F, 0.7490196F, 0.7647059F, 1.0F);
   public static Color COLOR_TEXT_GRAY_NS_HOVER = new Color(0.57254905F, 0.58431375F, 0.5921569F, 1.0F);
   public static Color COLOR_TEXT_GRAY_NS_ACTIVE = new Color(0.5019608F, 0.5137255F, 0.5294118F, 1.0F);
   public static Color COLOR_TEXT_GRAY_LEFT_NS = new Color(0.8392157F, 0.8392157F, 0.8392157F, 1.0F);
   public static Color COLOR_TEXT_GRAY_LEFT_NS_HOVER = new Color(0.7137255F, 0.7137255F, 0.7137255F, 1.0F);
   public static Color COLOR_TEXT_GRAY_LEFT_NS_ACTIVE = new Color(0.6509804F, 0.6509804F, 0.6509804F, 1.0F);
   public static Graph_CircleDraw graphCircleDraw;
   public static final Color COLOR_STARTINGMONEY_MIN = new Color(0.6F, 0.20392157F, 0.023529412F, 1.0F);
   public static final Color COLOR_STARTINGMONEY_0 = new Color(0.84705883F, 0.9411765F, 0.6509804F, 1.0F);
   public static final Color COLOR_STARTINGMONEY_MAX = new Color(0.1254902F, 0.5254902F, 0.27058825F, 1.0F);
   public static final Color COLOR_BUTTON_MENU_HOVER_BG = new Color(1.0F, 1.0F, 1.0F, 0.9F);
   public static final Color COLOR_BUTTON_MENU_ACTIVE_BG = new Color(1.0F, 1.0F, 1.0F, 0.8F);
   public static Color COLOR_BUTTON_MENU_TEXT = new Color(0.82F, 0.82F, 0.82F, 1.0F);
   public static Color COLOR_BUTTON_MENU_TEXT_NOT_CLICKABLE = new Color(0.78F, 0.78F, 0.78F, 0.4F);
   public static Color COLOR_BUTTON_MENU_TEXT_HOVERED = new Color(0.71F, 0.715F, 0.72F, 1.0F);
   public static Color COLOR_BUTTON_MENU_TEXT_ACTIVE = new Color(0.1F, 0.1F, 0.1F, 1.0F);
   public static Color COLOR_BUTTON_GAME_TEXT = new Color(0.376F, 0.388F, 0.376F, 1.0F);
   public static Color COLOR_BUTTON_GAME_TEXT_NOT_CLICKABLE = new Color(0.674F, 0.09F, 0.066F, 0.5F);
   public static Color COLOR_BUTTON_GAME_TEXT_ACTIVE = new Color(0.941F, 1.0F, 0.0F, 1.0F);
   public static Color COLOR_HOVER_TITLE = new Color(0.768F, 0.608F, 0.263F, 1.0F);
   public static Color COLOR_BUTTON_GAME_TEXT_HOVERED = new Color(0.445F, 0.445F, 0.445F, 1.0F);
   public static Color COLOR_BTN_M = new Color(0.38F, 0.38F, 0.38F, 1.0F);
   public static Color COLOR_BTN_M_NOT_CLICKABLE = new Color(0.49F, 0.49F, 0.49F, 0.5F);
   public static Color COLOR_BUTTON_GAME_TEXT_IMPORTANT = new Color(0.548F, 0.562F, 0.548F, 1.0F);
   public static Color COLOR_BUTTON_GAME_TEXT_IMPORTANT_HOVER = new Color(0.665F, 0.682F, 0.665F, 1.0F);
   public static Color COLOR_BUTTON_GAME_TEXT_IMPORTANT_ACTIVE = new Color(0.78F, 0.78F, 0.78F, 1.0F);
   public static Color COLOR_TEXT_NUM_OF_PROVINCES = new Color(0.8039216F, 0.59607846F, 0.0F, 1.0F);
   public static final Color COLOR_TEXT_GOLDEN_AGE = new Color(0.9882353F, 0.8117647F, 0.2509804F, 1.0F);
   public static Color COLOR_GRADIENT_BLUE = new Color(0.14117648F, 0.1882353F, 0.27450982F, 0.775F);
   public static final Color COLOR_MESSAGE_TITLE = new Color(0.2F, 0.6F, 0.4F, 0.775F);
   public static final Color COLOR_GRADIENT_TITLE_BLUE_LIGHT_ALLIANCE = new Color(0.0F, 0.21960784F, 0.61960787F, 0.775F);
   public static Color COLOR_GRADIENT_MENU_BLUE = new Color(0.03529412F, 0.050980393F, 0.12941177F, 0.85F);
   public static boolean reverseDirectionX = true;
   public static boolean reverseDirectionY = true;
   public static int DIFFICULTY = 1;
   public static int FOG_OF_WAR = 1;
   public static boolean FILL_THE_MAP = true;
   public static boolean RANDOM_PLACEMENT = false;
   public static boolean RANDOM_FILL = false;
   public static boolean SANDBOX_MODE = false;
   public static boolean SANDBOX_MODE_AI = false;
   public static boolean INGAME_WORLD_EDITOR = false;
   public static boolean DISABLE_DISEASES = false;
   public static boolean PXSX = false;
   public static boolean SPECTATOR_MODE = false;
   public static boolean SPECTATOR_MODE_LOCK_CIV = false;
   public static int SPECTATOR_MODE_DECLARE_WAR_MODE = -1;
   public static boolean SPECTATOR_MODE_DIPLOMACY_ACTIONS_MODE = false;
   public static boolean MOVE_AND_RECRUIT_ARMY_AT_WAR_BY_AI = false;
   public static boolean RECRUIT_AND_COUNTERATTACK = false;
   public static boolean SAVED_GAME_LOADED = false;
   public static boolean SAVED_GAME_LOADED_2 = false;
   public static boolean TOTAL_WARMODE = false;
   public static boolean AGE_OF_CHAOS_MODE = false;
   public static int AGE_OF_CHAOS_TURNS = 50;
   public static int AGE_OF_CHAOS_CIVS = 4;
   public static boolean ENABLE_NUKES = true;
   public static boolean LEADERS_CAN_DIE = false;
   public static boolean USE_NEW_DECLARE_WAR_SYSTEM = true;
   public static int USE_OLD_DECLARE_WAR_CHANGE_100 = 0;
   public static int MAX_PROVINCES_FOR_ALLIANCE_PROPOSAL = 20;
   public static int PROPOSE_ALLIANCE_CHANCE_100 = 62;
   public static float ARMY_RETREAT = 0.0F;
   public static float CAPITULATION = 0.26F;
   public static int GET_SPY_MESSAGE_ABOUT_AI_PREPARING_FOR_WAR_CHANCE_1000 = 58;
   public static int COLONIZATION_AUTO_EXPAND_CHANCE = 100;
   public static boolean NUKES_MIN_YEAR_ENABLED = true;
   public static int WAR_CANT_BE_DECLARED_IN_FIRST_X_TURNS = 4;
   public static boolean AI_UNIONS_ENABLED = false;
   public static boolean AI_CONQUER_VASSALS = false;
   public static boolean AI_VASSALS_CAN_DECLARE_WARS = false;
   public static int AI_CONQUER_OWN_VASSALS_IF_OVER = 50;
   public static int MOVEMENT_POINTS_EXTRA = 0;
   public static float MOVEMENT_POINTS_MAX_MODIFIER = 1.5F;
   public static int DIPLOMACY_POINTS_EXTRA = 0;
   public static int TECHNOLOGY_LEVEL_BONUS_ARMY_DEFENSE = 100;
   public static int TECHNOLOGY_LEVEL_BONUS_ARMY_ATTACK = 110;
   public static float ASSIMILATION_SPEED_MODIFIER = 1.0F;
   public static float POPULATION_GROWTH_RATE = 1.0F;
   public static float ECONOMY_GROWTH_RATE = 1.0F;
   public static float PEACE_TREATY_VICTORY_POINTS_MODIFIER = 1.0F;
   public static int BUILD_NUKES_EXTRA_COST = 0;
   public static int NUKES_TOP_CIVS_DEFAULT = 14;
   public static int NUKES_TOP_CIVS = NUKES_TOP_CIVS_DEFAULT;
   public static float NUKES_REQUIRED_TECH_LVL = 0.75F;
   public static float PLUNDER_MODIFIER = 1.0F;
   public static boolean AI_PLUNDER_ENABLED = true;
   public static boolean VASSALS_CAN_DECLARE_INDEPENDENCE = true;
   public static float ASSIMILATION_COST_MODIFIER = 1.0F;
   public static List<Integer> AGE_OF_CHAOS_CIVS_LIST = new ArrayList<>();
   public static float REBELS_POWER = 1.5F;
   public static int MIN_ARMY_REQUIRED_TO_ATTACK = 19;
   public static final int DEFAULT_ARMY_NOT_SET_UPED = -1;
   public static final int DEFAULT_ARMY = 750;
   public static final int DEFAULT_ARMY_MAX = 25000;
   public static final int DEFAULT_POPULATION = 65000;
   public static final int DEFAULT_POPULATION_MAX = 2000000;
   public static final int DEFAULT_ECONOMY = 32000;
   public static final int DEFAULT_ECONOMY_MAX = 1000000;
   public static final int DEFAULT_MONEY = 4500;
   public static final int DEFAULT_MONEY_MIN = -10000;
   public static final int DEFAULT_MONEY_MAX = 75000;
   public static final int DEFAULT_MONEY_MIN2 = -100000;
   public static final int DEFAULT_MONEY_MAX2 = 100000;
   public static final int DEFAULT_MONEY_NOT_SET_UPED = -999999;
   public static final Color RANDOM_CIVILIZATION_COLOR = new Color(0.03F, 0.03F, 0.05F, 1.0F);
   public static final String CIVILIZATION_FLAG_NOT_FOUND = "ran.png";
   public static final float DEFAULT_GOODS_LEVEL = 0.2F;
   public static final float DEFAULT_RESEARCH_LEVEL = 0.0F;
   public static final float DEFAULT_INVESTMENTS_LEVEL = 0.16F;
   public static int PLAYER_TURN_ID = 0;
   public static boolean regroupArmyMode = false;
   public static List<Integer> chosenProvinces_Regroup = new ArrayList<>();
   public static boolean chooseProvinceMode = false;
   public static int chosenProvinceID = -1;
   public static boolean migrateMode = false;
   public static boolean chooseProvinceMode_BEFORE = false;
   public static int activeProvince_BEFORE = -1;
   public static int ACTIVE_PROVINCE_INFO;
   public static int activeCivilizationArmyID = 0;
   public static boolean VIEW_SHOW_VALUES = true;
   public static boolean SCENARIO_EDITOR_OCCUPATION = false;
   public static boolean SCENARIO_EDITOR_ASSIGN_ONLY_NEUTRAL = false;
   public static boolean SHOW_ALL_MOVES = false;
   public static boolean SHOW_ONLY_COMBAT_MOVES = true;
   public static final int NUM_OF_GAMES_WON_TON_UNLOCK_SANDBOX_MODE = 0;
   public static final String RANDOM_CIV_TAG = "ran";
   public static String RANDOM_CIVILIZATION = null;
   public static CFG.TopBox topBox = new CFG.TopBox();
   public static float fTerrainMode_LinePercentage;
   public static long lTerrainMode_LineTime;
   public static String sLoading = "Loading";
   public static int iLoadingWidth;
   public static String sVERSION = "Version";
   public static String sAUTHOR = null;
   public static String sTOTAL;
   public static String sTOTAL_WORLDS_POPULATION;
   public static Random oR = new Random();
   protected static String sLoadingText = "";
   protected static int iLoadingTextWidth = 0;
   protected static long loadingTime = 0L;
   protected static float LOADING_TEXT_FONT_SCALE = 0.7F;
   protected static final int LOADING_CHANGE_TEXT_TIME = 2500;
   public static int iDXW = 0;
   public static ServiceRibbon_GameData editorServiceRibbon_GameData;
   public static List<Color> editorServiceRibbon_Colors;
   public static final String FILE_MAP_INFORMATION = "config";
   public static final String FILE_MAP_INFORMATION_MOBILE = "config_Mobile";
   public static final String FILE_MAP_DATA = "data/";
   public static final String FILE_MAP_PROVINCES = "provinces/";
   public static final String FILE_MAP_ROUTES = "sea_routes/";
   public static final String FILE_MAP_WASTELAND_MAPS_PATH = "wasteland_maps/";
   public static final String FILE_MAP_FORMABLE_CIVS_PATH = "formable_civs/";
   public static final String FILE_MAP_CITIES_EDITOR = "cities/";
   public static final String FILE_MAP_LINES_SEA = "Lines_Sea.txt";
   public static final String FILE_MAP_DEFINED_SCALES = "DefinedScales.json";
   public static final String FILE_MAP_TRADE_ZONES_PATH = "trade_zones/";
   public static final String FILE_MAP_TRADE_ZONES_ZONES_PATH = "zones/";
   public static final String FILE_MAP_TRADE_ZONES_UPDATES_PATH = "zones_updates/";
   public static final String FILE_MAP_TRADE_ZONES_ROUTES_PATH = "routes/";
   public static final String FILE_MAP_ARMY_BOXES = "army_boxes/";
   public static final String FILE_MAP_SCALES_BG = "scales/";
   public static final String FILE_MAP_SCALE_PROVINCE_BG = "provinces/";
   public static final String FILE_MAP_CENTER_ARMY = "center";
   public static int activeCivInfoId = 0;
   private static Image activeCivFlag = null;
   public static List<Image> activeCivLeader = new ArrayList<>();
   public static int leaderFrameID = 0;
   public static int leaderFrameSize = 0;
   public static long leaderTime = 0L;
   public static long leaderFrame = 50L;
   public static String loadedLeader = "";
   public static int CIV_INFO_MENU_WIDTH = 325;
   public static List<Integer> pNCI = new ArrayList<>();
   public static List<String> pNC = new ArrayList<>();
   public static List<Integer> cNCI = new ArrayList<>();
   public static List<String> cNC = new ArrayList<>();
   public static Province_Cores_GameData province_CoresGD = null;
   public static FormableCivs_GameData formableCivs_GameData = null;
   public static Leader_GameData leaderGameData = null;
   public static Line_GameData editorLine_GameData = null;
   public static final float ALPHA_PROVINCE_REGIONS = 0.45F;
   public static final float ALPHA_PROVINCE_CONTINENTS = 0.7F;
   public static final float ALPHA_PROVINCE_TRADEZONES = 0.65F;
   public static Region_GameData editor_Region_GameData = null;
   public static Continent_GameData editor_Continent_GameData = null;
   public static String EDITOR_ACTIVE_GAMEDATA_TAG = null;
   public static String GO_TO_LINK = "";
   public static Package_ContinentsData editor_Package_ContinentsData = null;
   public static Package_RegionsData editor_Package_RegionsData = null;
   public static String CREATE_PACKAGE_CONTINENT_GAME_DATA_TAG = null;
   public static final Color COLOR_BUTTON_EXTRA_DESCRIPTION = new Color(1.0F, 1.0F, 1.0F, 0.4F);
   public static final float PROVINCE_ALPHA_TERRAIN = 0.55F;
   public static ReligionManager religionManager;
   public static TerrainTypesManager terrainTypesManager;
   public static final float PROVINCE_ALPHA_GROWTH_RATE = 0.5F;
   public static final float PROVINCE_ALPHA_GROWTH_RATE_INGAME = 0.5F;
   public static Color[] COLOR_GROWTH_RATE = new Color[]{
      new Color(1.0F, 0.9764706F, 0.64705884F, 0.5F),
      new Color(0.99607843F, 0.9607843F, 0.0F, 0.5F),
      new Color(0.99607843F, 0.8901961F, 0.0F, 0.5F),
      new Color(0.99607843F, 0.7490196F, 0.0F, 0.5F),
      new Color(0.99607843F, 0.60784316F, 0.0F, 0.5F),
      new Color(0.99607843F, 0.42352942F, 0.0F, 0.5F),
      new Color(0.99607843F, 0.23529412F, 0.0F, 0.5F),
      new Color(0.8627451F, 0.0F, 0.0F, 0.5F),
      new Color(0.54901963F, 0.0F, 0.0F, 0.5F),
      new Color(0.39215687F, 0.0F, 0.0F, 0.5F),
      new Color(0.3137255F, 0.0F, 0.0F, 0.5F)
   };
   public static final float PROVINCE_ALPHA_DISEASES = 0.725F;
   public static final float PROVINCE_ALPHA_ARMY = 0.575F;
   public static final Color COLOR_PROVINCE_ARMY_MIN = new Color(0.7058824F, 0.7058824F, 0.78431374F, 0.575F);
   public static final Color COLOR_PROVINCE_ARMY_MAX = new Color(0.96862745F, 0.9372549F, 0.39215687F, 0.575F);
   public static final float PROVINCE_ALPHA_PROVINCE_VALUE = 0.75F;
   public static int MAX_PROVINCE_VALUE = 10;
   public static Color[] COLOR_ECONOMY_GRADIENT = new Color[]{
      new Color(1.0F, 0.92156863F, 0.8F, 0.5F),
      new Color(1.0F, 0.83137256F, 0.65882355F, 0.5F),
      new Color(1.0F, 0.77254903F, 0.56078434F, 0.5F),
      new Color(1.0F, 0.7294118F, 0.47843137F, 0.5F),
      new Color(1.0F, 0.63529414F, 0.3254902F, 0.5F),
      new Color(0.96862745F, 0.54509807F, 0.19215687F, 0.5F),
      new Color(0.9411765F, 0.4627451F, 0.019607844F, 0.5F),
      new Color(0.88235295F, 0.3882353F, 0.0627451F, 0.5F),
      new Color(0.7921569F, 0.24313726F, 0.02745098F, 0.5F),
      new Color(0.7137255F, 0.09803922F, 0.015686275F, 0.5F),
      new Color(0.654902F, 0.08627451F, 0.011764706F, 0.5F)
   };
   public static float PROVINCE_ALPHA_TECHNOLOGY_LEVEL = 0.45F;
   public static Color[] COLOR_TECHNOLOGY_LEVEL = new Color[]{
      new Color(0.94509804F, 0.95686275F, 1.0F, PROVINCE_ALPHA_TECHNOLOGY_LEVEL),
      new Color(0.8784314F, 0.8784314F, 0.9647059F, PROVINCE_ALPHA_TECHNOLOGY_LEVEL),
      new Color(0.79607844F, 0.8039216F, 1.0F, PROVINCE_ALPHA_TECHNOLOGY_LEVEL),
      new Color(0.7019608F, 0.7137255F, 0.9019608F, PROVINCE_ALPHA_TECHNOLOGY_LEVEL),
      new Color(0.6117647F, 0.627451F, 0.9411765F, PROVINCE_ALPHA_TECHNOLOGY_LEVEL),
      new Color(0.49803922F, 0.5176471F, 0.9529412F, PROVINCE_ALPHA_TECHNOLOGY_LEVEL),
      new Color(0.34901962F, 0.38039216F, 0.9019608F, PROVINCE_ALPHA_TECHNOLOGY_LEVEL),
      new Color(0.21960784F, 0.2509804F, 0.8509804F, PROVINCE_ALPHA_TECHNOLOGY_LEVEL),
      new Color(0.07450981F, 0.101960786F, 0.5803922F, PROVINCE_ALPHA_TECHNOLOGY_LEVEL),
      new Color(0.05490196F, 0.08235294F, 0.52156866F, PROVINCE_ALPHA_TECHNOLOGY_LEVEL),
      new Color(0.043137256F, 0.07058824F, 0.43137255F, PROVINCE_ALPHA_TECHNOLOGY_LEVEL)
   };
   public static int iLOAH = 0;
   public static long loaTM = 0L;
   public static final int LOATIV = 2500;
   public static String sACTIVE_DIPLOMACY_COLORS_TAG;
   public static DiplomacyColors_GameData2 diplomacyColors_GameData;
   public static String sLOATXT = "";
   public static int iLOADW = 0;
   public static long PRT = 0L;
   public static final int PRTIV = 6500;
   public static float ALPHA_DIPLOMACY = 0.35F;
   public static final Color COLOR_SLIDER_BORDER = new Color(0.42745098F, 0.32941177F, 0.14901961F, 1.0F);
   public static final Color COLOR_PORT_m1 = new Color(0.9607843F, 0.9607843F, 0.9607843F, 0.25F);
   public static final Color COLOR_PORT_0 = new Color(0.7607843F, 0.7647059F, 0.8039216F, 0.25F);
   public static final Color COLOR_PORT_1 = new Color(0.0F, 0.27450982F, 0.50980395F, 0.55F);
   public static final Color COLOR_FORT_1 = new Color(0.972549F, 0.63529414F, 0.3372549F, 0.55F);
   public static final Color COLOR_FORT_2 = new Color(0.9490196F, 0.52156866F, 0.14117648F, 0.55F);
   public static final Color COLOR_WATCH_TOWER = new Color(0.11764706F, 0.21176471F, 0.3372549F, 0.55F);
   public static final Color COLOR_FARM = new Color(0.11764706F, 0.3529412F, 0.21960784F, 0.55F);
   public static final Color COLOR_FARM1 = new Color(0.5647059F, 0.93333334F, 0.5647059F, 0.55F);
   public static final Color COLOR_FARM2 = new Color(0.39215687F, 0.78431374F, 0.47058824F, 0.55F);
   public static final Color COLOR_FARM3 = new Color(0.23529412F, 0.7019608F, 0.44313726F, 0.55F);
   public static final Color COLOR_FARM4 = new Color(0.18039216F, 0.54509807F, 0.34117648F, 0.55F);
   public static final Color COLOR_FARM5 = new Color(0.11764706F, 0.3529412F, 0.21960784F, 0.55F);
   public static final Color COLOR_IN_CONSTRUCTION = new Color(1.0F, 0.7490196F, 0.0F, 0.55F);
   public static final Color COLOR_LIBRARY = new Color(0.0F, 0.2F, 0.4F, 0.55F);
   public static final Color COLOR_LIBRARY1 = new Color(0.6784314F, 0.84705883F, 0.9019608F, 0.55F);
   public static final Color COLOR_LIBRARY2 = new Color(0.39215687F, 0.58431375F, 0.92941177F, 0.55F);
   public static final Color COLOR_LIBRARY3 = new Color(0.25490198F, 0.4117647F, 0.88235295F, 0.55F);
   public static final Color COLOR_LIBRARY4 = new Color(0.0F, 0.29803923F, 0.6F, 0.55F);
   public static final Color COLOR_LIBRARY5 = new Color(0.0F, 0.2F, 0.4F, 0.55F);
   public static final Color COLOR_MARKET = new Color(0.27450982F, 0.50980395F, 0.7058824F, 0.55F);
   public static final Color COLOR_MARKET1 = new Color(0.6901961F, 0.8784314F, 0.9019608F, 0.55F);
   public static final Color COLOR_MARKET2 = new Color(0.5294118F, 0.80784315F, 0.92156863F, 0.55F);
   public static final Color COLOR_MARKET3 = new Color(0.39215687F, 0.58431375F, 0.92941177F, 0.55F);
   public static final Color COLOR_MARKET4 = new Color(0.27450982F, 0.50980395F, 0.7058824F, 0.55F);
   public static final Color COLOR_MARKET5 = new Color(0.09803922F, 0.09803922F, 0.4392157F, 0.55F);
   public static final Color COLOR_NUKE = new Color(0.7490196F, 0.18431373F, 0.14117648F, 0.55F);
   public static final Color COLOR_SUPPLY = new Color(0.41960785F, 0.5568628F, 0.13725491F, 0.55F);
   public static final Color COLOR_WORKSHOP = new Color(0.4392157F, 0.5019608F, 0.5647059F, 0.55F);
   public static final Color COLOR_WORKSHOP1 = new Color(0.7529412F, 0.7529412F, 0.7529412F, 0.55F);
   public static final Color COLOR_WORKSHOP2 = new Color(0.6627451F, 0.6627451F, 0.6627451F, 0.55F);
   public static final Color COLOR_WORKSHOP3 = new Color(0.4392157F, 0.5019608F, 0.5647059F, 0.55F);
   public static final Color COLOR_WORKSHOP4 = new Color(0.27450982F, 0.27450982F, 0.27450982F, 0.55F);
   public static final Color COLOR_WORKSHOP5 = new Color(0.18431373F, 0.30980393F, 0.30980393F, 0.55F);
   public static final Color COLOR_ARMOURY = new Color(0.6F, 0.0F, 0.0F, 0.55F);
   public static final Color COLOR_BUILT = new Color(0.2F, 0.4F, 0.8F, 0.45F);
   public static final Color COLOR_WONDERS = new Color(0.0F, 0.5019608F, 0.2509804F, 0.55F);
   public static final Color COLOR_WAR_DARK = new Color(0.47058824F, 0.0F, 0.0F, 0.55F);
   public static final Color COLOR_WAR_BRIGHT = new Color(0.8627451F, 0.078431375F, 0.23529412F, 0.55F);
   public static final Color COLOR_SANCTIONS = new Color(0.81960785F, 0.36078432F, 0.36078432F, 0.55F);
   public static final Color COLOR_FORTIFICATIONS_0 = new Color(0.9019608F, 0.9019608F, 0.9019608F, 0.45F);
   public static final Color COLOR_FORTIFICATIONS_1 = new Color(0.13725491F, 0.5882353F, 0.11764706F, 0.6F);
   public static final Color COLOR_FORTIFICATIONS_1_MOUNTAINS = new Color(0.105882354F, 0.43137255F, 0.09019608F, 0.6F);
   public static int PROVINCE_BORDER_THICKNESS = 1;
   public static int PROVINCE_BORDER_DASHED_THICKNESS = 1;
   public static final Color COLOR_PROVINCE_BORDER_CIV_REGION = new Color(0.9411765F, 0.7529412F, 0.15294118F, 1.0F);
   public static final float MAX_SCALE_DASHED = 4.0F;
   public static Color COLOR_PROVINCE_DASHED = new Color(0.04F, 0.04F, 0.04F, 0.64705884F);
   public static Color COLOR_PROVINCE_SEABYSEA = new Color(0.94F, 0.94F, 0.95F, 0.07F);
   public static Color COLOR_PROVINCE_STRAIGHT = new Color(0.0F, 0.0F, 0.0F, 1.0F);
   public static Color COLOR_PROVINCE_STRAIGHT2 = new Color(0.0F, 0.0F, 0.0F, 0.3F);
   public static Color COLOR_PROVINCE_ACTIVE_PROVINCE_BORDER = new Color(1.0F, 0.91764706F, 0.015686275F, 1.0F);
   public static float fMOVE_MENU_PERCENTAGE;
   public static long lMOVE_MENU_TIME;
   public static View backToMenu = View.eMAINMENU;
   public static View goToMenu = View.eMAINMENU;
   public static View goToMenu2 = View.eMAINMENU;
   public static String CREATE_SCENARIO_GAME_DATA_TAG = null;
   public static boolean CREATE_SCENARIO_IS_PART_OF_CAMPAIGN = false;
   public static List<Integer> lCREATE_SCENARIO_IS_PART_OF_CAMPAIGN_CIVSIDS = new ArrayList<>();
   public static String CREATE_SCENARIO_NAME = "";
   public static String CREATE_SCENARIO_AUTHOR = "";
   public static String CREATE_SCENARIO_WIKI = "";
   public static int CREATE_SCENARIO_AGE = 0;
   public static int iCreateScenario_ActiveProvinceID;
   public static int createScenarioAssignProvsCiv = -1;
   public static List<List<Scenario_GameData_Technology>> lCreateScenario_TechnologyBContinents;
   public static boolean RELOAD_SCENARIO = false;
   public static List<Undo_AssignProvinceCiv> lCreateScenario_UndoAssignProvsCivID;
   public static String chosenAlphabetCharachter = null;
   public static String sSearch = null;
   public static List<Integer> lCreateScenario_UndoWastelandProvinces;
   public static boolean bSetWasteland_AvailableProvinces = true;
   public static int iNumOfAvailableProvinces = 0;
   public static int iNumOfAvailableProvincesWidth = 0;
   public static int iNumOfWastelandProvinces = 0;
   public static int iNumOfWastelandProvincesWidth = 0;
   public static List<Image> flagOfCivilizationH = new ArrayList<>();
   public static boolean MANAGE_DIPLOMACY_DRAW_HELP_LINE = true;
   public static int MANAGE_DIPLOMACY_CUSTOMIZE_ALLIANCE_ID = 1;
   public static int MANAGE_DIPLOMACY_CUSTOMIZE_RELATIONS_CIV_ID = 1;
   public static int MANAGE_DIPLOMACY_CUSTOMIZE_RELATIONS_CIV_ID2 = 0;
   public static int MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV1 = -1;
   public static int MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV2 = -1;
   public static String sAtWar = null;
   public static Report_Data reportData = null;
   public static FlagManager flagManager = new FlagManager();
   public static RandomGame_Manager randomGameManager = null;
   public static GameAges gameAges;
   public static MapModesManager mapModesManager;
   public static TimelapseManager timelapseManager = new TimelapseManager();
   public static TutorialManager tutorialManager = new TutorialManager();
   public static PeaceTreaty_Data peaceTreatyData = new PeaceTreaty_Data();
   public static HistoryManager historyManager;
   public static GameUpdate gameUpdate;
   public static LinesManager linesManager;
   public static LangManager lang;
   public static HolyRomanEmpire_Manager hreMgr = null;
   public static UnionFlagsToGenerate_Manager unionFlagsToGenerate_Manager = new UnionFlagsToGenerate_Manager();
   public static MenuManager menus;
   public static Map map;
   public static AI oAI;
   public static Toast toastM;
   public static Start_The_Game_Data startTheGameData;
   public static Pallet_Manager palletManager;
   public static IdeologiesManager ideologiesMgr;
   public static PlagueManager plagueManager;
   public static GameAction gameAction;
   public static NewGameManager gameNewGame;
   public static UnionsManager unionsManager;
   public static CreateVassal_Data createVassalData = null;
   public static TradeRequest_GameData tradeRequest = new TradeRequest_GameData();
   public static Ultimatum_GameData ultimatum = new Ultimatum_GameData();
   public static boolean brushMode = false;
   public static boolean selectMode = true;
   public static int slidePosX;
   public static int slidePosY;
   public static Color COLOR_CITY_NAME = new Color(0.9137255F, 0.9137255F, 0.9137255F, 0.85F);
   public static GlyphLayout glyphLay = new GlyphLayout();
   public static GlyphLayout glyphLayoutMoveUnits2 = new GlyphLayout();
   public static GlyphLayout glyphLayoutMoveUnits = new GlyphLayout();
   public static GlyphLayout glyphLayoutArmy = new GlyphLayout();
   public static List<BitmapFont> fontMain = new ArrayList<>();
   public static BitmapFont fontArmy = null;
   public static BitmapFont fontBorder = null;
   public static BitmapFont fontBorder2 = null;
   public static boolean lRBF = false;
   public static final float TEXT_SCALE = 0.9F;
   public static SFXManager SFXManager;
   public static final String FILE_UI_FONTS_PATH = "fonts/";
   public static final String FILE_UI_FONT_CHARACTERS_MAIN_PATH = "characters_main";
   public static final String FILE_UI_ICONS_PATH = "icons/";
   public static final String FILE_UI_INFOBOX_PATH = "infoBox/";
   public static final String FILE_UI_BOXES_PATH = "boxes/";
   public static final String FILE_UI_CROWNS_PATH = "crowns/";
   public static final String FILE_UI_BUTTONS_PATH = "buttons/";
   public static final String FILE_UI_GRADIENT_PATH = "gradients/";
   public static final String FILE_UI_SR_PATH = "sr/";
   public static final String FILE_UI_SR_OVER_PATH = "sr_over/";
   public static final String FILE_UI_NUKE_PATH = "nuke/";
   public static final String FILE_UI_TOPBAR_PATH = "top/";
   public static final String FILE_UI_BOTBAR_PATH = "bot/";
   public static final String FILE_UI_LINES_PATH = "lines/";
   public static final String FILE_UI_LOADING_PATH = "loading/";
   public static final String FILE_UI_FLAGS_PATH = "flags/";
   public static final String FILE_UI_TERRAIN_PATH = "terrain/";
   public static final String FILE_UI_BOTTOM_PATH = "bottom/";
   public static final String FILE_UI_EDITOR_PATH = "editor/";
   public static final String FILE_UI_DIALOG_PATH = "dialog/";
   public static final String FILE_UI_TITLE_PATH = "title/";
   public static final String FILE_UI_MAIN_MENU_PATH = "main_menu/";
   public static final String FILE_UI_NEW_GAME_PATH = "new_game/";
   public static final String FILE_UI_SLIDE_PATH = "slide/";
   public static final String FILE_UI_PICKER_PATH = "picker/";
   public static final String FILE_UI_FLAG_CAPITAL_PATH = "flag_capital/";
   public static final String FILE_UI_ARMY_PATH = "army/";
   public static final String FILE_UI_DIFFICULTY_PATH = "difficulty/";
   public static final String FILE_UI_GRAPH_PATH = "graph/";
   public static final String FILE_UI_SHIPS_PATH = "ships/";
   public static final String FILE_LANGUAGES_MOD_PATH = "languages/Bundle";
   public static final String FILE_GFX_SPARKS_PATH = "sparks/";
   public static final String FILE_UI_EVENTS_PATH = "events/";
   public static final String FILE_UI_EVENTS_DEFAULT = "default.png";
   public static final String FILE_UI_EVENTS_TEMPLATES_PATH = "templates/";
   public static final String FILE_UI_EVENTS_TEMPLATES_FILE = "EventTemplates.json";
   public static int ARMY_HEIGHT = 1;
   public static int TEXT_HEIGHT_DEFAULT = 1;
   public static int TEXT_HEIGHT_DEFAULT_SMALL = 1;
   public static int iProvinceNameWidth = -1;
   public static final Color COLOR_ARMYBG = new Color(0.0F, 0.0F, 0.0F, 0.8F);
   public static final Color COLOR_ARMY_CAPITAL_BG = new Color(0.0F, 0.0F, 0.0F, 1.0F);
   public static final Color COLOR_ARMY_BG_ACTIVE = new Color(1.0F, 1.0F, 1.0F, 1.0F);
   public static final Color COLOR_ARMY_BG_SEA = new Color(0.05490196F, 0.1254902F, 0.23529412F, 1.0F);
   public static final Color COLOR_ARMY_BG_ALLIANCE = new Color(0.019607844F, 0.09803922F, 0.1764706F, 1.0F);
   public static final Color COLOR_ARMY_TEXT_ALLIANCE = new Color(0.98039216F, 0.99607843F, 0.99607843F, 1.0F);
   public static final Color COLOR_ARMY_BG_VASSAL = new Color(0.078431375F, 0.23529412F, 0.10980392F, 1.0F);
   public static final Color COLOR_ARMY_BG_MOVEUNITS = new Color(0.129F, 0.078F, 0.063F, 0.9F);
   public static Color COLOR_ARMY_TEXT = new Color(0.88235295F, 0.88235295F, 0.27450982F, 1.0F);
   public static Color COLOR_ARMY_TEXT_ACTIVE = new Color(0.12156863F, 0.12156863F, 0.12156863F, 1.0F);
   public static final Color COLOR_ARMY_TEXT_ACTIVE_NON_PLAYER = new Color(0.88235295F, 0.88235295F, 0.27450982F, 1.0F);
   public static Color COLOR_ARMY_TEXT_CAPITAL_ACTIVE = new Color(0.99215686F, 0.99607843F, 0.99607843F, 1.0F);
   public static Color COLOR_ARMY_TEXT_SEA = new Color(0.8235294F, 0.8235294F, 0.8235294F, 1.0F);
   public static Color COLOR_ARMY_TEXT_SEA_ACTIVE = new Color(0.5294118F, 0.54901963F, 0.5686275F, 1.0F);
   public static final float TEXT_SCALE_TOP_VIEWS = 0.6F;
   public static Color COLOR_GOLD = new Color(0.87058824F, 0.85882354F, 0.12941177F, 1.0F);
   public static final Color COLOR_GOLD_HOVER = new Color(0.75686276F, 0.75686276F, 0.0F, 1.0F);
   public static final Color COLOR_GOLD_ACTIVE = new Color(0.6901961F, 0.6901961F, 0.0F, 1.0F);
   public static Color COLOR_MOVEMENT = new Color(0.25882354F, 0.68235296F, 0.9019608F, 1.0F);
   public static final Color COLOR_MOVEMENT_HOVER = new Color(0.2F, 0.6F, 0.8F, 1.0F);
   public static final Color COLOR_MOVEMENT_ACTIVE = new Color(0.16862746F, 0.5411765F, 0.69803923F, 1.0F);
   public static Color COLOR_MOVEMENT_ZERO = new Color(0.7490196F, 0.18431373F, 0.14117648F, 1.0F);
   public static final Color COLOR_MOVEMENT_ZERO_HOVER = new Color(0.6431373F, 0.10980392F, 0.08235294F, 1.0F);
   public static final Color COLOR_MOVEMENT_ZERO_ACTIVE = new Color(0.56078434F, 0.06666667F, 0.050980393F, 1.0F);
   public static Color COLOR_DIPLOMACY_POINTS = new Color(1.0F, 1.0F, 1.0F, 1.0F);
   public static final Color COLOR_DIPLOMACY_POINTS_HOVER = new Color(0.7882353F, 0.7882353F, 0.8F, 1.0F);
   public static final Color COLOR_DIPLOMACY_POINTS_ACTIVE = new Color(0.7529412F, 0.7529412F, 0.7529412F, 1.0F);
   public static final Color COLOR_BG_GAME_MENU_SHADOW = new Color(0.0F, 0.0F, 0.0F, 0.65F);
   public static final int REBELS_FLAGS_SIZE = 6;
   public static String keybMess = "";
   public static CFG.Keyboard_Action keyboardSave;
   public static CFG.Keyboard_Action keyboardDelete;
   public static CFG.Keyboard_Action_Write keyboardWrite;
   public static Menu_FlagPixel_Color flagPixelColor;
   public static int CIV_FLAG_WIDTH = 27;
   public static int CIV_FLAG_HEIGHT = 18;
   public static final int CIV_FLAG_WIDTH_FINAL = 27;
   public static final int CIV_FLAG_HEIGHT_FINAL = 18;
   public static boolean FLIP_Y_CIV_FLAG = false;
   public static byte FLIP_Y_CIV_FLAG_COUNTER = 0;
   public static final byte FLIP_Y_CIV_FLAG_COUNTER_TRIC = 3;
   public static int flagR;
   public static int flagG;
   public static int flagB;
   public static CFG.FlagEditorMode flagEditorMode = CFG.FlagEditorMode.PENCIL;
   public static Color COLOR_BOX_GRADIENT = new Color(0.14901961F, 0.17254902F, 0.23529412F, 1.0F);
   private static ByteArrayInputStream b;
   private static ObjectInputStream o;
   public static String jsi = "Łukasz Jakowski";
   public static final String VERSION = "2.01 Definitive Edition";
   public static int iAgeOfCivilizationsWidth = -1;
   public static final String LOGS_FILE = "logsAoH2DE.txt";
   public static boolean append = false;
   public static int appendNum = 0;
   public static String jsig = "Łukasz Jakowski Games";
   public static List<String> randomProvinceNames = new ArrayList<>();
   public static int numGold = 1;
   public static int numSilver = 1;
   public static int numBronze = 1;
   public static EventsManager eventsManager;
   public static Core core;
   public static DialogType dialogType = DialogType.EXIT_GAME;
   public static int iSelectCivilizationPlayerID = 0;
   public static Alliances_Names_GameData editorAlliancesNames_GameData = null;
   public static int EDIT_ALLIANCE_NAMES_BUNDLE_ID = 0;
   public static String CREATE_PACKAGE_ALLIANCE_NAMES_GAME_DATA_TAG = null;
   public static List<String> lRandomAlliancesNamesPackagesTags;
   public static Civilization_GameData3 editorCivilization_GameData;
   public static Achievement_Data achievementGD = null;
   public static ServiceRibbon_Manager serviceRibbonMgr;
   public static boolean loadedRobotoFont = true;
   public static final String sJakowski = "Łukasz Jakowski";
   public static final String sJakowski_2 = "Lukasz Jakowski";
   public static final String sJakowskiGames = "Łukasz Jakowski Games";
   public static final String sJakowskiGames_2 = "Lukasz Jakowski Games";
   public static int iJakowskiGamesWidth;
   public static final String sJakowskiGames_Presents = "presents";
   public static int iJakowskiGames_PresentsWidth;
   public static int SERVICE_RIBBON_WIDTH = 58;
   public static int SERVICE_RIBBON_HEIGHT = 16;
   public static final String BU = "Age of History 2: Definitive Edition";
   public static String jsiw = "Lukasz Jakowski";
   public static String jsigw = "Lukasz Jakowski Games";
   public static int iJGW;
   public static final String sJGP = "presents";
   public static int iJGPW;
   public static City editorCity;
   public static final String FILE_MAP_PROVINCE_NAMES = "province_names/";
   public static final String FILE_MAP_PROVINCE_NAMES_FILE = "names";
   public static final String FILE_MAP_SUGGESTED_OWNERS_PATH = "suggested_owners/";
   public static final String FILE_MAP_PRE_DEFINED_BORDERS_PATH = "predefined_borders/";
   public static final String FILE_MAP_CIVS_TEMPLATE_PATH = "civs_template/";
   public static final String FILE_MAP_CHALLENGES = "Challenges.json";

   public static final Color getColorLine() {
      return colorLine;
   }

   public static boolean getLoadHighTextureMapOverlay() {
      return !getIsDesktop() ? false : GameValues.gvMapOverlays.LOAD_HIGH_QUALITY_OVERLAYS;
   }

   public static final void loadFormableCiv_GameData(String nCivTag) {
      try {
         try {
            FileHandle file = Gdx.files.local("map/" + map.getFileActiveMapPath() + "formable_civs/" + nCivTag);
            formableCivs_GameData = (FormableCivs_GameData)deserialize(file.readBytes());
         } catch (GdxRuntimeException ex) {
            FileHandle file = FileManager.loadFile("map/" + map.getFileActiveMapPath() + "formable_civs/" + nCivTag);
            formableCivs_GameData = (FormableCivs_GameData)deserialize(file.readBytes());
         }
      } catch (ClassNotFoundException e) {
         exceptionStack(e);
      } catch (Exception e) {
         exceptionStack(e);
      }
   }

   public static final boolean doesNotExists_FormableCiv(String nCivTag) {
      for (int i = 1; i < core.getCivsSize(); i++) {
         if (nCivTag.equals(core.getCiv(i).getCivTag())) {
            return false;
         }
      }

      return true;
   }

   public static final boolean ownAllProvinces_FormableCiv(int nCivID) {
      for (int i = 0; i < formableCivs_GameData.getProvincesSize(); i++) {
         if (core.getProv(formableCivs_GameData.getProvinceID(i)).getWastelandLvl() < 0
            && core.getProv(formableCivs_GameData.getProvinceID(i)).getCivId() != nCivID) {
            return false;
         }
      }

      return true;
   }

   public static final int ownAllProvinces_FormableCiv_ControlsProvinces(int nCivID) {
      int out = 0;

      for (int i = 0; i < formableCivs_GameData.getProvincesSize(); i++) {
         if (core.getProv(formableCivs_GameData.getProvinceID(i)).getWastelandLvl() < 0
            && core.getProv(formableCivs_GameData.getProvinceID(i)).getCivId() == nCivID) {
            out++;
         }
      }

      return out;
   }

   public static final int ownAllProvinces_FormableCiv_NumOfProvinces(int nCivID) {
      int out = 0;

      for (int i = 0; i < formableCivs_GameData.getProvincesSize(); i++) {
         if (core.getProv(formableCivs_GameData.getProvinceID(i)).getWastelandLvl() < 0) {
            out++;
         }
      }

      return out;
   }

   public static final boolean isInFormableCivs(String nCivTag) {
      if (formableCivs_GameData.getFormableCivTag() != null && formableCivs_GameData.getFormableCivTag().equals(nCivTag)) {
         return true;
      }

      for (int i = 0; i < formableCivs_GameData.getClaimantsSize(); i++) {
         if (nCivTag.equals(formableCivs_GameData.getClaimant(i))) {
            return true;
         }
      }

      return false;
   }

   public static final boolean isInLeaderCivs(String nCivTag) {
      for (int i = 0; i < leaderGameData.getCivsSize(); i++) {
         if (nCivTag.equals(leaderGameData.getCiv(i))) {
            return true;
         }
      }

      return false;
   }

   public static final boolean readLocalFiles() {
      switch (Gdx.app.getType()) {
         case Android:
         case iOS:
            return true;
         case Desktop:
            return false;
         default:
            return false;
      }
   }

   public static final Color getPopulationColor(int nData, float nAlpha) {
      switch (nData / 10) {
         case 0:
            return getColorStep(COLOR_POP_GRADIENT[0], COLOR_POP_GRADIENT[1], nData % 10, 10, nAlpha);
         case 1:
            return getColorStep(COLOR_POP_GRADIENT[1], COLOR_POP_GRADIENT[2], nData % 10, 10, nAlpha);
         case 2:
            return getColorStep(COLOR_POP_GRADIENT[2], COLOR_POP_GRADIENT[3], nData % 10, 10, nAlpha);
         case 3:
            return getColorStep(COLOR_POP_GRADIENT[3], COLOR_POP_GRADIENT[4], nData % 10, 10, nAlpha);
         case 4:
            return getColorStep(COLOR_POP_GRADIENT[4], COLOR_POP_GRADIENT[5], nData % 10, 10, nAlpha);
         case 5:
            return getColorStep(COLOR_POP_GRADIENT[5], COLOR_POP_GRADIENT[6], nData % 10, 10, nAlpha);
         case 6:
            return getColorStep(COLOR_POP_GRADIENT[6], COLOR_POP_GRADIENT[7], nData % 10, 10, nAlpha);
         case 7:
            return getColorStep(COLOR_POP_GRADIENT[7], COLOR_POP_GRADIENT[8], nData % 10, 10, nAlpha);
         case 8:
            return getColorStep(COLOR_POP_GRADIENT[8], COLOR_POP_GRADIENT[9], nData % 10, 10, nAlpha);
         case 9:
            return getColorStep(COLOR_POP_GRADIENT[9], COLOR_POP_GRADIENT[10], nData % 10, 10, nAlpha);
         case 10:
            return new Color(COLOR_POP_GRADIENT[10].r, COLOR_POP_GRADIENT[10].g, COLOR_POP_GRADIENT[10].b, nAlpha);
         default:
            return new Color(COLOR_POP_GRADIENT[10].r, COLOR_POP_GRADIENT[10].g, COLOR_POP_GRADIENT[10].b, nAlpha);
      }
   }

   public static Color getWarDeathsColor(int nData, float nAlpha) {
      switch (nData / 10) {
         case 0:
            return getColorStep(COLOR_WAR_DEATHS[0], COLOR_WAR_DEATHS[1], nData % 10, 10, nAlpha);
         case 1:
            return getColorStep(COLOR_WAR_DEATHS[1], COLOR_WAR_DEATHS[2], nData % 10, 10, nAlpha);
         case 2:
            return getColorStep(COLOR_WAR_DEATHS[2], COLOR_WAR_DEATHS[3], nData % 10, 10, nAlpha);
         case 3:
            return getColorStep(COLOR_WAR_DEATHS[3], COLOR_WAR_DEATHS[4], nData % 10, 10, nAlpha);
         case 4:
            return getColorStep(COLOR_WAR_DEATHS[4], COLOR_WAR_DEATHS[5], nData % 10, 10, nAlpha);
         case 5:
            return getColorStep(COLOR_WAR_DEATHS[5], COLOR_WAR_DEATHS[6], nData % 10, 10, nAlpha);
         case 6:
            return getColorStep(COLOR_WAR_DEATHS[6], COLOR_WAR_DEATHS[7], nData % 10, 10, nAlpha);
         case 7:
            return getColorStep(COLOR_WAR_DEATHS[7], COLOR_WAR_DEATHS[8], nData % 10, 10, nAlpha);
         case 8:
            return getColorStep(COLOR_WAR_DEATHS[8], COLOR_WAR_DEATHS[9], nData % 10, 10, nAlpha);
         case 9:
            return getColorStep(COLOR_WAR_DEATHS[9], COLOR_WAR_DEATHS[10], nData % 10, 10, nAlpha);
         case 10:
            return new Color(COLOR_WAR_DEATHS[10].r, COLOR_WAR_DEATHS[10].g, COLOR_WAR_DEATHS[10].b, nAlpha);
         default:
            return new Color(COLOR_WAR_DEATHS[10].r, COLOR_WAR_DEATHS[10].g, COLOR_WAR_DEATHS[10].b, nAlpha);
      }
   }

   public static final Color getPopulationColorRed(int nData, float nAlpha) {
      switch (nData / 10) {
         case 0:
            return getColorStep(COLOR_POP_RED[0], COLOR_POP_RED[1], nData % 10, 10, nAlpha);
         case 1:
            return getColorStep(COLOR_POP_RED[1], COLOR_POP_RED[2], nData % 10, 10, nAlpha);
         case 2:
            return getColorStep(COLOR_POP_RED[2], COLOR_POP_RED[3], nData % 10, 10, nAlpha);
         case 3:
            return getColorStep(COLOR_POP_RED[3], COLOR_POP_RED[4], nData % 10, 10, nAlpha);
         case 4:
            return getColorStep(COLOR_POP_RED[4], COLOR_POP_RED[5], nData % 10, 10, nAlpha);
         case 5:
            return getColorStep(COLOR_POP_RED[5], COLOR_POP_RED[6], nData % 10, 10, nAlpha);
         case 6:
            return getColorStep(COLOR_POP_RED[6], COLOR_POP_RED[7], nData % 10, 10, nAlpha);
         case 7:
            return getColorStep(COLOR_POP_RED[7], COLOR_POP_RED[8], nData % 10, 10, nAlpha);
         case 8:
            return getColorStep(COLOR_POP_RED[8], COLOR_POP_RED[9], nData % 10, 10, nAlpha);
         case 9:
            return getColorStep(COLOR_POP_RED[9], COLOR_POP_RED[10], nData % 10, 10, nAlpha);
         case 10:
            return new Color(COLOR_POP_RED[10].r, COLOR_POP_RED[10].g, COLOR_POP_RED[10].b, nAlpha);
         default:
            return new Color(COLOR_POP_RED[10].r, COLOR_POP_RED[10].g, COLOR_POP_RED[10].b, nAlpha);
      }
   }

   public static final void wikiInforLink(String sCivTag) {
      try {
         try {
            FileHandle readFile = FileManager.loadFile("game/civilizations_informations/" + sCivTag);
            String sLine = readFile.readString();
            Gdx.net.openURI("https://en.wikipedia.org/wiki/" + sLine);
         } catch (GdxRuntimeException e) {
            FileHandle readFile = FileManager.loadFile("game/civilizations_informations/" + ideologiesMgr.getRealTag(sCivTag));
            String sLine = readFile.readString();
            Gdx.net.openURI("https://en.wikipedia.org/wiki/" + sLine);
         }
      } catch (GdxRuntimeException ex) {
         toastM.addM(lang.get("NoData"));
      }
   }

   public static final String getwikiinforlink(String sCivTag) {
      try {
         try {
            FileHandle readFile = FileManager.loadFile("game/civilizations_informations/" + sCivTag);
            String sLine = readFile.readString();
            return "https://en.wikipedia.org/wiki/" + sLine;
         } catch (GdxRuntimeException e) {
            FileHandle readFile = FileManager.loadFile("game/civilizations_informations/" + ideologiesMgr.getRealTag(sCivTag));
            String sLine = readFile.readString();
            return "https://en.wikipedia.org/wiki/" + sLine;
         }
      } catch (GdxRuntimeException ex) {
         return "/";
      }
   }

   public static final String getResPath() {
      if (XXXHDPI) {
         return "interface/XXXH/";
      } else if (XXHDPI) {
         return "interface/XXH/";
      } else {
         return XHDPI ? "interface/XH/" : "interface/H/";
      }
   }

   public static final String getResPathS() {
      if (XXXHDPI) {
         return "XXXH/";
      } else if (XXHDPI) {
         return "XXH/";
      } else {
         return XHDPI ? "XH/" : "H/";
      }
   }

   public static final String getResPathSH() {
      return "H/";
   }

   public static final int getUIScale() {
      if (XXXHDPI) {
         return 3;
      } else if (XXHDPI) {
         return 2;
      } else {
         return XHDPI ? 1 : 0;
      }
   }

   public static Point_XY2 getRandomPointToCenterTheMap() {
      return new Point_XY2(oR.nextInt(map.getMpB().getWidthM() / map.getMpB().getMapSc3()), oR.nextInt(map.getMpB().getHeightM() / map.getMpB().getMapSc3()));
   }

   public static Color getRandomColor() {
      return new Color(oR.nextInt(256) / 255.0F, oR.nextInt(256) / 255.0F, oR.nextInt(256) / 255.0F, 1.0F);
   }

   public static Color_GameData getRandomColorGameData() {
      return new Color_GameData(oR.nextInt(256) / 255.0F, oR.nextInt(256) / 255.0F, oR.nextInt(256) / 255.0F);
   }

   public static void setRenderO(boolean nRENDER) {
   }

   public static boolean getMetProv(int nProvinceID) {
      try {
         return core.getPlayer(PLAYER_TURN_ID).getMetProv(nProvinceID);
      } catch (Exception ex) {
         return true;
      }
   }

   public static boolean getMetCiv(int nCivID) {
      try {
         return core.getPlayer(PLAYER_TURN_ID).getMetCiv(nCivID);
      } catch (Exception ex) {
         return true;
      }
   }

   public static boolean getMetCiv_AllPlayers(int nCivID) {
      for (int i = 0; i < core.getPlayersSize(); i++) {
         if (core.getCiv(core.getPlayer(i).getCivId()).getNumOfProvs() > 0 && core.getPlayer(i).getMetCiv(nCivID)) {
            return true;
         }
      }

      return false;
   }

   public static long getPROVINCE_BORDER_ANIMATION_TIME(String nKey) {
      try {
         return PROVINCE_BORDER_ANIMATION_TIME.get(nKey);
      } catch (Exception ex) {
         return 0L;
      }
   }

   public static final void saveSettings_ActiveMap() {
      try {
         FileHandle file;
         if (FileManager.IS_MAC) {
            file = Gdx.files.external("settings/settings_mapAoH2DE");
         } else {
            file = Gdx.files.local("settings/settings_mapAoH2DE");
         }

         SaveActiveMap_GameData tempLA = new SaveActiveMap_GameData();
         tempLA.iActiveMapID = map.getActiveMapIDN();
         tempLA.iActiveMapScale = map.getMapScale_PreExtra(map.getActiveMapIDN());
         file.writeBytes(serialize(tempLA), false);
      } catch (IOException ex) {
         if (LOGs) {
            exceptionStack(ex);
         }
      }
   }

   public static final void saveSettings_LoadingStatus() {
   }

   public static final void saveSettings() {
      try {
         if (getIsDesktop()) {
            Json json = EventsJ.getJson();
            json.setTypeName("class");
            json.setUsePrototypes(false);
            json.setOutputType(OutputType.javascript);
            FileHandle file;
            if (FileManager.IS_MAC) {
               file = Gdx.files.external("settings/settingsAoH2DE.txt");
            } else {
               file = Gdx.files.local("settings/settingsAoH2DE.txt");
            }

            file.writeString(json.prettyPrint(settingsGD), false);
         }
      } catch (Exception ex) {
         if (LOGs) {
            exceptionStack(ex);
         }
      }

      try {
         FileHandle file;
         if (FileManager.IS_MAC) {
            file = Gdx.files.external("settings/settingsAoH2DE");
         } else {
            file = Gdx.files.local("settings/settingsAoH2DE");
         }

         file.writeBytes(serialize(settingsGD), false);
      } catch (IOException ex) {
         if (LOGs) {
            exceptionStack(ex);
         }
      }
   }

   public static final void loadSettings() {
      boolean settingsLoaded = false;

      try {
         if (getIsDesktop()) {
            FileHandle fileE = FileManager.loadFile("settings/settingsAoH2DE.txt");
            if (fileE.exists()) {
               Json json = EventsJ.getJson();
               settingsGD = json.fromJson(SettingsGD.class, fileE.readString());
               AoCGame.LEFT = AoCGame.LEFT + settingsGD.MENU_EXTRA_LEFT;
               settingsLoaded = true;
            }
         }
      } catch (Exception ex) {
         exceptionStack(ex);
      }

      if (!settingsLoaded) {
         try {
            FileHandle fileS = FileManager.loadFile("settings/settingsAoH2DE");
            settingsGD = (SettingsGD)deserialize(fileS.readBytes());
            AoCGame.LEFT = AoCGame.LEFT + settingsGD.MENU_EXTRA_LEFT;
         } catch (Exception e) {
            if (!getIsDesktop()) {
               settingsGD.CAPITAL_FLAGS_HIGH = true;
               settingsGD.SPROVN = 1;
               settingsGD.ANDROID_LOAD_MAP_OVERLAYS = false;
               settingsGD.CLOUDS = false;
            }
         }
      }

      try {
         COLOR_PROVINCE_STRAIGHT = new Color(
            settingsGD.borderStraight.getR(), settingsGD.borderStraight.getG(), settingsGD.borderStraight.getB(), COLOR_PROVINCE_STRAIGHT.a
         );
         COLOR_PROVINCE_DASHED = new Color(
            settingsGD.borderDashed.getR(), settingsGD.borderDashed.getG(), settingsGD.borderDashed.getB(), COLOR_PROVINCE_DASHED.a
         );
      } catch (Exception var3) {
      }

      Core.updateDrawCapitalFlagMap();
   }

   public static Color getColor_CivInfo_Text(boolean isActive, boolean isHovered) {
      return isActive ? COLOR_TEXT_CIV_INFO_ACTIVE : (isHovered ? COLOR_TEXT_CIV_INFO_HOVER : COLOR_TEXT_CIV_INFO);
   }

   public static Color getColor_CivInfo_InGame_Text(boolean isActive, boolean isHovered) {
      return isActive ? COLOR_TEXT_CIV_INFO_ACTIVE : (isHovered ? COLOR_TEXT_CIV_INFO_HOVER : COLOR_NEUTRAL);
   }

   public static final String getWikiInforLinkClear(String sCivTag) {
      try {
         try {
            FileHandle readFile = FileManager.loadFile("game/civilizations_informations/" + sCivTag);
            return readFile.readString();
         } catch (GdxRuntimeException e) {
            FileHandle readFile = FileManager.loadFile("game/civilizations_informations/" + ideologiesMgr.getRealTag(sCivTag));
            return readFile.readString();
         }
      } catch (GdxRuntimeException ex) {
         return lang.get("NoData");
      }
   }

   public static final List<String> getFileNames_O(String nPath) {
      List<String> filesNames = new ArrayList<>();
      FileHandle dirHandle;
      if (Gdx.app.getType() == ApplicationType.Android) {
         dirHandle = FileManager.loadFile(nPath);
      } else {
         dirHandle = FileManager.loadFile(nPath);
      }

      for (FileHandle entry : dirHandle.list()) {
         filesNames.add(entry.name());
      }

      return filesNames;
   }

   public static final List<String> getFileNames_O_Classic(String nPath) {
      List<String> filesNames = new ArrayList<>();
      FileHandle dirHandle;
      if (FileManager.IS_MAC) {
         dirHandle = Gdx.files.external(nPath);
      } else if (Gdx.app.getType() == ApplicationType.Android) {
         dirHandle = Gdx.files.internal(nPath);
      } else {
         dirHandle = Gdx.files.internal(nPath);
      }

      for (FileHandle entry : dirHandle.list()) {
         filesNames.add(entry.name());
      }

      return filesNames;
   }

   protected static final List<String> getFileNames_Absolute(String nPath) {
      List<String> filesNames = new ArrayList<>();
      FileHandle dirHandle = Gdx.files.absolute(nPath);

      for (FileHandle entry : dirHandle.list()) {
         filesNames.add(entry.name());
      }

      return filesNames;
   }

   public static final List<String> getFileNames2(String nPath) {
      List<String> filesNames = new ArrayList<>();
      if (Gdx.app.getType() != ApplicationType.Android) {
         return filesNames;
      }

      List<String> filesNames1 = new ArrayList<>();
      if (filesNames1 == null) {
         return null;
      }

      FileHandle dirHandle = FileManager.loadFile(nPath);

      for (FileHandle entry : dirHandle.list()) {
         filesNames.add(entry.name());
      }

      List<String> filesNames2 = new ArrayList<>();
      FileHandle dirHandle2 = Gdx.files.local(nPath);

      for (FileHandle entry : dirHandle2.list()) {
         filesNames2.add(entry.name());
      }

      return filesNames2.size() > filesNames.size() ? filesNames2 : filesNames;
   }

   public static final int getFileNames_Length2(String nPath) {
      FileHandle dirHandle;
      if (Gdx.app.getType() == ApplicationType.Android) {
         dirHandle = FileManager.loadFile(nPath);
      } else {
         dirHandle = FileManager.loadFile(nPath);
      }

      return dirHandle.list().length;
   }

   public static final String getDifficultyName(int i) {
      switch (i) {
         case 0:
            return lang.get(GameValues.gvDifficulty.BEGINNER_NAME);
         case 1:
            return lang.get(GameValues.gvDifficulty.NORMAL_NAME);
         case 2:
            return lang.get(GameValues.gvDifficulty.HARD_NAME);
         case 3:
         default:
            return lang.get(GameValues.gvDifficulty.LEGENDARY_NAME);
         case 4:
            return lang.get(GameValues.gvDifficulty.EXTREME_NAME);
      }
   }

   public static final String getFogOfWarName(int i) {
      switch (i) {
         case 0:
            return lang.get("Off");
         case 2:
            return lang.get("Discovery");
         default:
            return lang.get("Classic");
      }
   }

   public static final boolean isInTheCivGameTag(String nCivTag) {
      for (int i = 1; i < core.getCivsSize(); i++) {
         if (nCivTag.equals(core.getCiv(i).getCivTag())) {
            return true;
         }
      }

      return false;
   }

   public static final boolean isInTheGame_OrIsFormableCiv(String nCivTag) {
      for (int i = 1; i < core.getCivsSize(); i++) {
         if (nCivTag.equals(core.getCiv(i).getCivTag())) {
            return true;
         }
      }

      for (int i = 1; i < core.getCivsSize(); i++) {
         for (int j = 0; j < core.getCiv(i).getTagsCanFormCSize(); j++) {
            if (nCivTag.equals(core.getCiv(i).getTagsCanFormC(j))) {
               return true;
            }
         }
      }

      return false;
   }

   public static void addRemoveChosenProvinceRegroup(int id) {
      if (!chosenProvinces_Regroup.contains(id)) {
         chosenProvinces_Regroup.add(id);
      } else {
         try {
            if (chosenProvinces_Regroup.size() < 2) {
               return;
            }

            for (int i = chosenProvinces_Regroup.size() - 1; i >= 0; i--) {
               if (chosenProvinces_Regroup.get(i) == id) {
                  chosenProvinces_Regroup.remove(i);
                  return;
               }
            }
         } catch (Exception ex) {
            exceptionStack(ex);
         }
      }
   }

   public static void addChosenProvinceRegroup(int id) {
      if (!chosenProvinces_Regroup.contains(id)) {
         chosenProvinces_Regroup.add(id);
      }
   }

   public static void removeChosenProvinceRegroup(int id) {
      try {
         for (int i = chosenProvinces_Regroup.size() - 1; i >= 0; i--) {
            if (chosenProvinces_Regroup.get(i) == id) {
               chosenProvinces_Regroup.remove(i);
               return;
            }
         }
      } catch (Exception ex) {
         exceptionStack(ex);
      }
   }

   public static void clearChosenProvinceRegroup() {
      chosenProvinces_Regroup.clear();
   }

   public static final int getCostOfRecruitArmyMoney_Instantly(int nProvinceID) {
      return (int)(
         GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT * GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT_CONSCRIPT_EXTRA
            - (
               core.getProv(nProvinceID).getLvlOfArmoury() > 0
                  ? GameValues.gvBuildingArmoury.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT_REDUCTION * core.getProv(nProvinceID).getLvlOfArmoury()
                  : 0
            )
      );
   }

   public static final int getCostOfRecruitArmyMoney_Mercenaries() {
      return (int)(GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT * GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT_MERCENARIES_EXTRA);
   }

   public static final void drawVersion_LEFT_BOT(SpriteBatch oSB, int iTranslateX) {
      Renderer.drawText(
         oSB,
         FONT_REGULAR_SMALL,
         sVERSION + ": " + "2.01 Definitive Edition",
         PADD + iTranslateX,
         GAMEHEIGHT - PADD - TEXT_HEIGHT_DEFAULT_SMALL,
         new Color(1.0F, 1.0F, 1.0F, 0.25F)
      );
   }

   public static final void drawJakowskiGames_RIGHT_BOT(SpriteBatch oSB, int iTranslateX) {
      Renderer.drawText(
         oSB,
         FONT_REGULAR_SMALL,
         gLG(),
         GAMEWIDTH - PADD - iJGW + iTranslateX,
         GAMEHEIGHT - TEXT_HEIGHT_DEFAULT_SMALL - PADD,
         new Color(1.0F, 1.0F, 1.0F, 0.25F)
      );
   }

   public static final void drawJakowskiGames_RIGHT_BOT(SpriteBatch oSB, int iTranslateX, float nPerc) {
      Renderer.drawText(
         oSB,
         FONT_REGULAR_SMALL,
         gLG(),
         GAMEWIDTH - PADD - iJGW + iTranslateX,
         GAMEHEIGHT - TEXT_HEIGHT_DEFAULT_SMALL - PADD,
         new Color(1.0F, 1.0F, 1.0F, 0.25F)
      );
   }

   public static void drL0A(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, int nHeight, float nProgress) {
      drL0A(oSB, nPosX, nPosY, nWidth, nHeight, nProgress, "");
   }

   public static void drL0A(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, int nHeight, float nProgress, String extraText) {
      if (nProgress > 1.0F) {
         nProgress = 1.0F;
      } else if (nProgress < 0.0F) {
         nProgress = 0.0F;
      }

      if (System.currentTimeMillis() - 2500L > loaTM) {
         try {
            sLoadingText = lang.getLOA("L" + oR.nextInt(lang.iLNOT)) + "..";
            loadingTime = System.currentTimeMillis();
            glyphLay.setText(fontMain.get(0), sLoadingText);
            iLoadingTextWidth = (int)(glyphLay.width * LOADING_TEXT_FONT_SCALE);
         } catch (IllegalArgumentException ex) {
            if (LOGs) {
               exceptionStack(ex);
            }
         }
      }

      long PRESENTS_TIME = 0L;
      if (PRESENTS_TIME == 0L) {
         PRESENTS_TIME = System.currentTimeMillis();
      }

      if (System.currentTimeMillis() < PRESENTS_TIME) {
         int tH = TEXT_HEIGHT_DEFAULT * 3 + PADD * 8;
         int tY = GAMEHEIGHT / 2 - tH / 2;
         oSB.setColor(COLOR_GRADIENT_MENU_BLUE);
         IMGManager.getIMG(Images.pix255).draw(oSB, 0, tY, GAMEWIDTH, tH);
         oSB.setColor(COLOR_GRADIENT_BLUE.r, COLOR_GRADIENT_BLUE.g, COLOR_GRADIENT_BLUE.b, 0.225F);
         IMGManager.getIMG(Images.line32Off1).draw(oSB, 0, tY, GAMEWIDTH, tH);
         oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.6F));
         IMGManager.getIMG(Images.gradient).draw(oSB, 0, tY, GAMEWIDTH, PADD);
         IMGManager.getIMG(Images.gradient).draw(oSB, 0, tY + tH - PADD, GAMEWIDTH, PADD, false, true);
         oSB.setColor(COLOR_CREATE_NEW_GAME_BOX_PLAYERS);
         IMGManager.getIMG(Images.pix255).draw(oSB, 0, tY + 1, GAMEWIDTH, 1);
         IMGManager.getIMG(Images.pix255).draw(oSB, 0, tY + tH - 2, GAMEWIDTH, 1);
         oSB.setColor(0.0F, 0.0F, 0.0F, 0.325F);
         IMGManager.getIMG(Images.pix255).draw(oSB, 0, tY, GAMEWIDTH, 1);
         IMGManager.getIMG(Images.pix255).draw(oSB, 0, tY + tH - 1, GAMEWIDTH, 1);
         oSB.setColor(Color.WHITE);
         oSB.setColor(Color.WHITE);
         drawTextDefault(oSB, getLukaszJakowskiGames(), GAMEWIDTH / 2 - iJakowskiGamesWidth / 2, tY + PADD * 2 + PADD / 2, COLOR_HOVER_TITLE);
         drawTextDefault(oSB, "presents", GAMEWIDTH / 2 - iJakowskiGames_PresentsWidth / 2, tY + TEXT_HEIGHT_DEFAULT + PADD * 3 + PADD / 2, COLOR_HOVER_TITLE);
         drawTextDefault(
            oSB,
            "Age of History 2: Definitive Edition",
            GAMEWIDTH / 2 - iJakowskiGamesWidth / 2,
            tY + TEXT_HEIGHT_DEFAULT * 2 + PADD * 5 + PADD / 2,
            COLOR_TEXT_NUM_OF_PROVINCES
         );
         oSB.setColor(Color.WHITE);
      }

      oSB.setColor(new Color(0.019607844F, 0.02745098F, 0.03529412F, 0.75F));
      IMGManager.getIMG(Images.pix255).drawO(oSB, nPosX, nPosY - IMGManager.getIMG(Images.pix255).getHeight(), (int)(nWidth * nProgress), nHeight);
      oSB.setColor(new Color(0.043137256F, 0.05882353F, 0.07450981F, 0.65F));
      IMGManager.getIMG(Images.pix255)
         .drawO(oSB, nPosX + (int)(nWidth * nProgress), nPosY - IMGManager.getIMG(Images.pix255).getHeight(), nWidth - (int)(nWidth * nProgress), nHeight);
      oSB.setColor(COLOR_LOADING_SPLIT);
      IMGManager.getIMG(Images.pix255).drawO(oSB, nPosX + (int)(nWidth * nProgress), nPosY - IMGManager.getIMG(Images.pix255).getHeight(), 1, nHeight);
      oSB.setColor(Color.WHITE);
      IMGManager.getIMG(Images.loading_rect_edge)
         .draw2O(
            oSB,
            nPosX,
            nPosY - IMGManager.getIMG(Images.loading_rect_edge).getHeight(),
            nWidth - IMGManager.getIMG(Images.loading_rect_edge).getWidth(),
            nHeight - IMGManager.getIMG(Images.loading_rect_edge).getHeight()
         );
      IMGManager.getIMG(Images.loading_rect_edge)
         .draw2O(
            oSB,
            nPosX + nWidth - IMGManager.getIMG(Images.loading_rect_edge).getWidth(),
            nPosY - IMGManager.getIMG(Images.loading_rect_edge).getHeight(),
            IMGManager.getIMG(Images.loading_rect_edge).getWidth(),
            nHeight - IMGManager.getIMG(Images.loading_rect_edge).getHeight(),
            true
         );
      IMGManager.getIMG(Images.loading_rect_edge)
         .draw2O(
            oSB,
            nPosX,
            nPosY + nHeight - IMGManager.getIMG(Images.loading_rect_edge).getHeight() * 2,
            nWidth - IMGManager.getIMG(Images.loading_rect_edge).getWidth(),
            IMGManager.getIMG(Images.loading_rect_edge).getHeight(),
            false,
            true
         );
      IMGManager.getIMG(Images.loading_rect_edge)
         .drawO(
            oSB,
            nPosX + nWidth - IMGManager.getIMG(Images.loading_rect_edge).getWidth(),
            nPosY + nHeight - IMGManager.getIMG(Images.loading_rect_edge).getHeight(),
            true,
            true
         );
      oSB.setColor(new Color(COLOR_CREATE_NEW_GAME_BOX_PLAYERS.r, COLOR_CREATE_NEW_GAME_BOX_PLAYERS.g, COLOR_CREATE_NEW_GAME_BOX_PLAYERS.b, 0.45F));
      IMGManager.getIMG(Images.line32Off1).drawO(oSB, nPosX, nPosY - IMGManager.getIMG(Images.line32Off1).getHeight(), nWidth, 1);
      IMGManager.getIMG(Images.line32Off1).drawO(oSB, nPosX, nPosY + nHeight - 1 - IMGManager.getIMG(Images.line32Off1).getHeight(), nWidth, 1);
      Renderer.drawTextWithShadow(
         oSB,
         FONT_BOLD,
         sLOATXT,
         nPosX + nWidth / 2 - iLOADW / 2,
         nPosY + (nHeight - iLOAH) / 2,
         new Color(COLOR_FLAG_FRAME.r, COLOR_FLAG_FRAME.g, COLOR_FLAG_FRAME.b, 1.0F)
      );
      Renderer.drawTextWithShadow(
         oSB,
         FONT_BOLD,
         sLoading + " " + (int)(nProgress * 100.0F) + "%" + extraText,
         nPosX,
         nPosY - PADD - TEXT_HEIGHT_DEFAULT,
         new Color(COLOR_FLAG_FRAME.r, COLOR_FLAG_FRAME.g, COLOR_FLAG_FRAME.b, 1.0F)
      );
      oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.35F));
      IMGManager.getIMG(Images.gameLogo)
         .draw2O(
            oSB,
            nPosX + nWidth - IMGManager.getIMG(Images.gameLogo).getWidth(),
            nPosY - PADD * 2 - IMGManager.getIMG(Images.gameLogo).getHeight() * 2,
            IMGManager.getIMG(Images.gameLogo).getWidth(),
            IMGManager.getIMG(Images.gameLogo).getHeight()
         );
      oSB.setColor(Color.WHITE);
      IMGManager.getIMG(Images.gameLogo)
         .draw2O(
            oSB,
            nPosX + nWidth - IMGManager.getIMG(Images.gameLogo).getWidth(),
            nPosY - PADD * 2 - IMGManager.getIMG(Images.gameLogo).getHeight() * 2,
            (int)(IMGManager.getIMG(Images.gameLogo).getWidth() * nProgress),
            IMGManager.getIMG(Images.gameLogo).getHeight()
         );
   }

   public static final void drawLogo_Square(SpriteBatch oSB, int nPosX, int nPosY, int tempSize) {
      oSB.setColor(Color.BLACK);
      IMGManager.getIMG(Images.pix255).drawO(oSB, nPosX, nPosY - IMGManager.getIMG(Images.pix255).getHeight(), tempSize, tempSize);
      oSB.setColor(Color.WHITE);
      map.getMpB().drawMap_LogoSquare(oSB, nPosX, nPosY, tempSize, tempSize);
      oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 1.0F));
      IMGManager.getIMG(Images.gradient).drawO(oSB, nPosX, nPosY - IMGManager.getIMG(Images.gradient).getHeight(), tempSize, (int)(tempSize * 0.15F));
      IMGManager.getIMG(Images.gradient)
         .drawO(
            oSB,
            nPosX,
            nPosY - IMGManager.getIMG(Images.gradient).getHeight() + tempSize - (int)(tempSize * 0.15F),
            tempSize,
            (int)(tempSize * 0.15F),
            false,
            true
         );
      IMGManager.getIMG(Images.sliderGradient)
         .drawO(oSB, nPosX, nPosY - IMGManager.getIMG(Images.sliderGradient).getHeight(), (int)(tempSize * 0.15F), tempSize, false, false);
      IMGManager.getIMG(Images.sliderGradient)
         .drawO(
            oSB,
            nPosX + tempSize - (int)(tempSize * 0.15F),
            nPosY - IMGManager.getIMG(Images.sliderGradient).getHeight(),
            (int)(tempSize * 0.15F),
            tempSize,
            true,
            false
         );
      oSB.setColor(COLOR_FLAG_FRAME);
      IMGManager.getIMG(Images.pix255).drawO(oSB, nPosX + 1, nPosY - IMGManager.getIMG(Images.pix255).getHeight() + 1, tempSize - 2, 1);
      IMGManager.getIMG(Images.pix255).drawO(oSB, nPosX + 1, nPosY + tempSize - IMGManager.getIMG(Images.pix255).getHeight() - 2, tempSize - 2, 1);
      IMGManager.getIMG(Images.pix255).drawO(oSB, nPosX + 1, nPosY - IMGManager.getIMG(Images.pix255).getHeight() + 1, 1, tempSize - 2);
      IMGManager.getIMG(Images.pix255).drawO(oSB, nPosX + tempSize - 2, nPosY - IMGManager.getIMG(Images.pix255).getHeight() + 1, 1, tempSize - 2);
      oSB.setColor(Color.WHITE);
      if (IMGManager.getIMG(Images.gameLogo).getWidth() > tempSize * 0.5F) {
         IMGManager.getIMG(Images.gameLogo)
            .drawO(
               oSB,
               nPosX + tempSize - PADD - (int)(IMGManager.getIMG(Images.gameLogo).getWidth() * 0.5F),
               nPosY + tempSize - PADD - IMGManager.getIMG(Images.gameLogo).getHeight() - (int)(IMGManager.getIMG(Images.gameLogo).getHeight() * 0.5F),
               (int)(IMGManager.getIMG(Images.gameLogo).getWidth() * 0.5F),
               (int)(IMGManager.getIMG(Images.gameLogo).getHeight() * 0.5F)
            );
      } else {
         IMGManager.getIMG(Images.gameLogo)
            .drawO(
               oSB,
               nPosX + tempSize - PADD - IMGManager.getIMG(Images.gameLogo).getWidth(),
               nPosY + tempSize - PADD - IMGManager.getIMG(Images.gameLogo).getHeight()
            );
      }
   }

   public static final int getActiveCivInfo_BasedOnActiveProvinceID(int nProvinceID) {
      if (nProvinceID >= 0) {
         if (FOG_OF_WAR == 2) {
            return core.getProv(nProvinceID).getCivId() > 0 && getMetProv(nProvinceID)
               ? core.getProv(nProvinceID).getCivId()
               : core.getPlayer(PLAYER_TURN_ID).getCivId();
         } else {
            return core.getProv(nProvinceID).getCivId() > 0 ? core.getProv(nProvinceID).getCivId() : core.getPlayer(PLAYER_TURN_ID).getCivId();
         }
      } else {
         return core.getPlayer(PLAYER_TURN_ID).getCivId();
      }
   }

   public static final int getActiveCivInfoId() {
      return activeCivInfoId;
   }

   public static final void setActiveCivInfoFlag(Image nFlag) {
      try {
         disposeActiveCivFlagD();
         activeCivFlag = nFlag;
      } catch (Exception ex) {
         exceptionStack(ex);
      }
   }

   public static final void setActiveCivInfoId(int nActiveCivInfo) {
      try {
         disposeActiveCivFlagD();
         activeCivInfoId = nActiveCivInfo;
         if (core.getCiv(activeCivInfoId).getCivTag().indexOf(59) > 0) {
            unionFlagsToGenerate_Manager.lFlags.add(new UnionFlagsToGenerate());
            int tGenerateID = unionFlagsToGenerate_Manager.lFlags.size() - 1;
            String[] tempD = core.getCiv(activeCivInfoId).getCivTag().split(";");

            for (int i = 0; i < tempD.length; i++) {
               unionFlagsToGenerate_Manager.lFlags.get(tGenerateID).lTags.add(tempD[i]);
            }

            unionFlagsToGenerate_Manager.lFlags.get(tGenerateID).typeOfAction = UnionFlagsToGenerate_TypesOfAction.ACTIVE_CIV_INFO;
            return;
         }

         try {
            if (!activeCivLeader.isEmpty()
               && (
                  core.getCiv(activeCivInfoId).civGD.leaderData == null
                     || core.getCiv(activeCivInfoId).civGD.leaderData.getImage().length() == 0
                     || !loadedLeader.equals(core.getCiv(activeCivInfoId).civGD.leaderData.getImage())
               )) {
               disposeActiveCivLeader();
            }
         } catch (Exception var6) {
         }

         if (core.getCiv(activeCivInfoId).civGD.leaderData != null
            && core.getCiv(activeCivInfoId).civGD.leaderData.getImage().length() > 0
            && !loadedLeader.equals(core.getCiv(activeCivInfoId).civGD.leaderData.getImage())) {
            leaderFrameID = 0;
            leaderFrameSize = 0;
            leaderTime = currentTimeMillis;

            try {
               loadedLeader = core.getCiv(activeCivInfoId).civGD.leaderData.getImage();
               int dotIndex = core.getCiv(activeCivInfoId).civGD.leaderData.getImage().lastIndexOf(46);
               if (dotIndex != -1 && getIsDesktop()) {
                  String name = core.getCiv(activeCivInfoId).civGD.leaderData.getImage().substring(0, dotIndex);
                  String extension = core.getCiv(activeCivInfoId).civGD.leaderData.getImage().substring(dotIndex);
                  if (FileManager.loadFile("game/leadersIMG/" + name + "0" + extension).exists()) {
                     for (int i = 0; i < 256 && FileManager.loadFile("game/leadersIMG/" + name + i + extension).exists(); i++) {
                        activeCivLeader.add(new Image(new Texture(FileManager.loadFile("game/leadersIMG/" + name + i + extension)), TextureFilter.Linear));
                     }
                  } else {
                     activeCivLeader.add(
                        new Image(
                           new Texture(FileManager.loadFile("game/leadersIMG/" + core.getCiv(activeCivInfoId).civGD.leaderData.getImage())),
                           TextureFilter.Linear
                        )
                     );
                  }

                  leaderFrameSize = activeCivLeader.size();
               } else {
                  activeCivLeader.add(
                     new Image(
                        new Texture(FileManager.loadFile("game/leadersIMG/" + core.getCiv(activeCivInfoId).civGD.leaderData.getImage())), TextureFilter.Linear
                     )
                  );
                  leaderFrameSize = activeCivLeader.size();
               }
            } catch (Exception ex) {
               disposeActiveCivLeader();
            }
         }
      } catch (Exception ex) {
         exceptionStack(ex);
      }
   }

   public static final void updateActiveCivInfo_CreateNewGame() {
      menus.getCreate_NewGame_Civ_Info().getMenuElem(1).setTextE("" + core.getCiv(activeCivInfoId).getCivName());
      menus.getCreate_NewGame_Civ_Info().getMenuElem(0).setTextE("" + core.getCiv(activeCivInfoId).getRankPos());
      menus.getCreate_NewGame_Civ_Info().getMenuElem(3).setCurr(activeCivInfoId);
      menus.getCreate_NewGame_Civ_Info()
         .getMenuElem(4)
         .setVisibleE(core.getCiv(activeCivInfoId).civGD.leaderData != null && core.getCiv(activeCivInfoId).civGD.leaderData.getName().length() > 0);
      if (menus.getCreate_NewGame_Civ_Info().getMenuElem(4).getVisibleE()) {
         menus.getCreate_NewGame_Civ_Info().getMenuElem(4).setTextE(core.getCiv(activeCivInfoId).civGD.leaderData.getName());
      }

      if (menus.getCreate_NewGame_Civ_Info().getMenuElem(4).getVisibleE()) {
         menus.getCreate_NewGame_Civ_Info().getMenuElem(3).setHeightE(PADD * 2 + TEXT_HEIGHT_DEFAULT);
         menus.getCreate_NewGame_Civ_Info().getMenuElem(4).setHeightE(PADD * 2 + TEXT_HEIGHT_DEFAULT);
         int totalH = menus.getCreate_NewGame_Civ_Info().getHeightM();
         int elemH = (int)(TEXT_HEIGHT_DEFAULT + TEXT_HEIGHT_DEFAULT * 0.8F * 2.0F + PADD * 2);
         totalH -= elemH;
         totalH = Math.min(totalH, menus.getCreate_NewGame_Civ_Info().getMenuElem(2).getPosY() * 2);
         int elementH2 = (menus.getCreate_NewGame_Civ_Info().getHeightM() - menus.getCreate_NewGame_Civ_Info().getMenuElem(2).getPosY() * 2 - PADD * 4) / 3;
         menus.getCreate_NewGame_Civ_Info().getMenuElem(1).setPosY(menus.getCreate_NewGame_Civ_Info().getMenuElem(2).getPosY());
         menus.getCreate_NewGame_Civ_Info().getMenuElem(1).setHeightE(elementH2);
         menus.getCreate_NewGame_Civ_Info().getMenuElem(3).setPosY(menus.getCreate_NewGame_Civ_Info().getMenuElem(2).getPosY() + PADD + elementH2);
         menus.getCreate_NewGame_Civ_Info().getMenuElem(3).setHeightE(elementH2);
         menus.getCreate_NewGame_Civ_Info().getMenuElem(4).setPosY(menus.getCreate_NewGame_Civ_Info().getMenuElem(2).getPosY() + PADD * 2 + elementH2 * 2);
         menus.getCreate_NewGame_Civ_Info().getMenuElem(4).setHeightE(elementH2);
      } else {
         int elementH2 = (menus.getCreate_NewGame_Civ_Info().getHeightM() - menus.getCreate_NewGame_Civ_Info().getMenuElem(2).getPosY() * 2 - PADD * 4) / 3;
         menus.getCreate_NewGame_Civ_Info().getMenuElem(1).setPosY(menus.getCreate_NewGame_Civ_Info().getMenuElem(2).getPosY());
         menus.getCreate_NewGame_Civ_Info().getMenuElem(1).setHeightE(elementH2);
         menus.getCreate_NewGame_Civ_Info().getMenuElem(3).setPosY(menus.getCreate_NewGame_Civ_Info().getMenuElem(2).getPosY() + PADD + elementH2);
         menus.getCreate_NewGame_Civ_Info().getMenuElem(3).setHeightE(elementH2);
      }

      menus.getCreate_NewGame_Civ_Info_Stats().getMenuElem(1).setTextE("" + getNumberWthSpaces("" + core.getCiv(activeCivInfoId).countPop()));

      try {
         menus.getCreate_NewGame_Civ_Info_Stats()
            .getMenuElem(3)
            .setTextE(
               ""
                  + (
                     core.getProv(core.getCiv(activeCivInfoId).getCapitalProvID()).getCitiesSize() > 0
                        ? core.getProv(core.getCiv(activeCivInfoId).getCapitalProvID()).getCit(0).getCityName()
                        : core.getProv(core.getCiv(activeCivInfoId).getCapitalProvID()).getName()
                  )
            );
      } catch (IndexOutOfBoundsException ex) {
         menus.getCreate_NewGame_Civ_Info_Stats().getMenuElem(3).setTextE(lang.get("NoData"));
      }

      try {
         int nLargestCity = core.getCiv(activeCivInfoId).getProvID(0);

         for (int i = 1; i < core.getCiv(activeCivInfoId).getNumOfProvs(); i++) {
            if (core.getProv(nLargestCity).getPop().getPops() < core.getProv(core.getCiv(activeCivInfoId).getProvID(i)).getPop().getPops()) {
               nLargestCity = core.getCiv(activeCivInfoId).getProvID(i);
            }
         }

         menus.getCreate_NewGame_Civ_Info_Stats()
            .getMenuElem(5)
            .setTextE(
               core.getProv(nLargestCity).getCitiesSize() > 0 ? core.getProv(nLargestCity).getCit(0).getCityName() : core.getProv(nLargestCity).getName()
            );
         menus.getCreate_NewGame_Civ_Info_Stats().getMenuElem(5).setCurr(nLargestCity);
      } catch (IndexOutOfBoundsException ex) {
         menus.getCreate_NewGame_Civ_Info_Stats().getMenuElem(5).setTextE(lang.get("NoData"));
      }

      List<Integer> nCivs = new ArrayList<>();
      List<Integer> nData = new ArrayList<>();
      boolean addNewData = true;

      for (int i = 0; i < core.getCiv(activeCivInfoId).getNumOfProvs(); i++) {
         for (int j = 0; j < core.getProv(core.getCiv(activeCivInfoId).getProvID(i)).getPop().getNatsSize(); j++) {
            addNewData = true;

            for (int k = 0; k < nCivs.size(); k++) {
               if (nCivs.get(k) == core.getProv(core.getCiv(activeCivInfoId).getProvID(i)).getPop().getCivID(j)) {
                  addNewData = false;
                  nData.set(k, nData.get(k) + core.getProv(core.getCiv(activeCivInfoId).getProvID(i)).getPop().getPopulationID(j));
                  break;
               }
            }

            if (addNewData) {
               nCivs.add(core.getProv(core.getCiv(activeCivInfoId).getProvID(i)).getPop().getCivID(j));
               nData.add(core.getProv(core.getCiv(activeCivInfoId).getProvID(i)).getPop().getPopulationID(j));
            }
         }
      }

      if (nCivs.size() == 0) {
         nCivs.add(activeCivInfoId);
         nData.add(1);
      }

      addNewData = menus.getCreate_NewGame_Civ_Info_Stats().getMenuElem(6).getIsInView();
      menus.getCreate_NewGame_Civ_Info_Stats()
         .setMenuElem(
            6,
            new Graph_Circle(
               menus.getCreate_NewGame_Civ_Info_Stats().getMenuElem(6).getPosXE(),
               menus.getCreate_NewGame_Civ_Info_Stats().getMenuElem(6).getPosY(),
               nData,
               nCivs,
               null
            ) {
               @Override
               public void buildElemHover() {
                  this.menuElemHover = CFG.core.getHover_PopulationOfCiv(CFG.getActiveCivInfoId());
               }
            }
         );
      menus.getCreate_NewGame_Civ_Info_Stats().getMenuElem(6).setIsInView(addNewData);
      menus.getCreate_NewGame_Civ_Info_Stats().getMenuElem(6).setAnotherView(false);
      menus.getCreate_NewGame_Civ_Info_Stats().getMenuElem(6).setCheckboxSt(false);
      menus.getCreate_NewGame_Civ_Info_Stats().getMenuElem(7).setTextE("" + getPrecision2(gameAction.getCivMovementPoints(activeCivInfoId) / 10.0F, 10));
      menus.getCreate_NewGame_Civ_Info_Stats().getMenuElem(8).setTextE("" + (int)(core.getCiv(activeCivInfoId).getTechLevel() * 100.0F) / 100.0F);
      menus.getCreate_NewGame_Civ_Info_Stats().getMenuElem(10).setTextE("" + getNumber_SHORT(core.getCiv(activeCivInfoId).countEco()));
      menus.getCreate_NewGame_Civ_Info_Stats().getMenuElem(12).setCurr(getCivDifficulty(activeCivInfoId));
      menus.getCreate_NewGame_Civ_Info_Stats().getMenuElem(13).setCurr(core.getCiv(activeCivInfoId).getHappiness());
      menus.getCreate_NewGame_Civ_Info_Stats().getMenuElem(14).setCurr(core.getCiv(activeCivInfoId).getIdeology());
      menus.getCreate_NewGame_Civ_Info_Stats().getMenuElem(15).setCurr(core.getCiv(activeCivInfoId).getReligionID());
      menus.getCreate_NewGame_Civ_Info_Stats()
         .getMenuElem(15)
         .setTextE("" + religionManager.getReligion(core.getCiv(activeCivInfoId).getReligionID()).getName());
      if (core.getCiv(activeCivInfoId).getIsPartOfHolyRomanEmpire()) {
         menus.getCreate_NewGame_Civ_Info_Stats().getMenuElem(14).setCurr(-1);
         if (hreMgr.getHRE().getIsEmperor(activeCivInfoId)) {
            menus.getCreate_NewGame_Civ_Info_Stats().getMenuElem(14).setTextE(lang.get("Emperor"));
         } else if (hreMgr.getHRE().getIsElector(activeCivInfoId)) {
            menus.getCreate_NewGame_Civ_Info_Stats().getMenuElem(14).setTextE(lang.get("Elector"));
         } else {
            menus.getCreate_NewGame_Civ_Info_Stats().getMenuElem(14).setTextE(lang.get("Prince"));
         }
      } else {
         menus.getCreate_NewGame_Civ_Info_Stats().getMenuElem(14).setCurr(core.getCiv(activeCivInfoId).getIdeology());
         menus.getCreate_NewGame_Civ_Info_Stats()
            .getMenuElem(14)
            .setTextE("" + ideologiesMgr.getIdeologyID(core.getCiv(activeCivInfoId).getIdeology()).getName());
      }

      menus.rebuildCreate_NewGame_Civ_Info_Diplomacy();
      menus.getCreate_NewGame_Civ_Info_Stats().getMenuElem(0).setVisibleE(false);
      menus.getCreate_NewGame_Civ_Info_Stats().getMenuElem(2).setVisibleE(false);
      menus.getCreate_NewGame_Civ_Info_Stats().getMenuElem(4).setVisibleE(false);
   }

   public static final int getCivDifficulty(int nCivID) {
      float fOut = 5.0F;
      if (ideologiesMgr.getIdeologyID(core.getCiv(nCivID).getIdeology()).CAN_BECOME_CIVILIZED > 0) {
         fOut += 10.8F;
      }

      fOut += 65.0F * core.getCiv(nCivID).getRankPos() / core.getCivsSize();
      List<Integer> tempNeighboors = new ArrayList<>();

      for (int i = 0; i < core.getCiv(nCivID).getNumOfProvs(); i++) {
         for (int j = 0; j < core.getProv(core.getCiv(nCivID).getProvID(i)).getNeighProvincesSize(); j++) {
            if (core.getProv(core.getProv(core.getCiv(nCivID).getProvID(i)).getNeighProvinces(j)).getCivId() > 0) {
               boolean wasAdded = false;

               for (int k = 0; k < tempNeighboors.size(); k++) {
                  if (tempNeighboors.get(k) == core.getProv(core.getProv(core.getCiv(nCivID).getProvID(i)).getNeighProvinces(j)).getCivId()) {
                     wasAdded = true;
                     break;
                  }
               }

               if (!wasAdded) {
                  tempNeighboors.add(core.getProv(core.getProv(core.getCiv(nCivID).getProvID(i)).getNeighProvinces(j)).getCivId());
               }
            }
         }
      }

      fOut += tempNeighboors.size();

      for (int k = 0; k < tempNeighboors.size(); k++) {
         fOut += 2.68F * Math.min((float)core.getCiv(tempNeighboors.get(k)).getRankScore() / core.getCiv(nCivID).getRankScore(), 1.85F);
      }

      return Math.min((int)fOut, 100);
   }

   public static final void updateActiveCivilizationInfoInGame() {
      menus.getInGame_CivInfo().getMenuElem(1).setTextE("" + core.getCiv(activeCivInfoId).getCivName());
      menus.getInGame_CivInfo().getMenuElem(0).setTextE("" + core.getCiv(activeCivInfoId).getRankPos());
      menus.getInGame_CivInfo().getMenuElem(3).setCurr(activeCivInfoId);
      menus.getInGame_CivInfo()
         .getMenuElem(4)
         .setVisibleE(core.getCiv(activeCivInfoId).civGD.leaderData != null && core.getCiv(activeCivInfoId).civGD.leaderData.getName().length() > 0);
      if (menus.getInGame_CivInfo().getMenuElem(4).getVisibleE()) {
         menus.getInGame_CivInfo().getMenuElem(4).setTextE(core.getCiv(activeCivInfoId).civGD.leaderData.getName());
      }

      if (menus.getInGame_CivInfo().getMenuElem(4).getVisibleE()) {
         menus.getInGame_CivInfo().getMenuElem(3).setHeightE(PADD * 2 + TEXT_HEIGHT_DEFAULT);
         menus.getInGame_CivInfo().getMenuElem(4).setHeightE(PADD * 2 + TEXT_HEIGHT_DEFAULT);
         int totalH = menus.getInGame_CivInfo().getHeightM();
         int elemH = (int)(TEXT_HEIGHT_DEFAULT + TEXT_HEIGHT_DEFAULT * 0.8F * 2.0F + PADD * 2);
         totalH -= elemH;
         totalH = Math.min(totalH, menus.getInGame_CivInfo().getMenuElem(2).getPosY() * 2);
         int elementH2 = (menus.getInGame_CivInfo().getHeightM() - menus.getInGame_CivInfo().getMenuElem(2).getPosY() * 2 - PADD * 4) / 3;
         menus.getInGame_CivInfo().getMenuElem(1).setPosY(menus.getInGame_CivInfo().getMenuElem(2).getPosY());
         menus.getInGame_CivInfo().getMenuElem(1).setHeightE(elementH2);
         menus.getInGame_CivInfo().getMenuElem(3).setPosY(menus.getInGame_CivInfo().getMenuElem(2).getPosY() + PADD + elementH2);
         menus.getInGame_CivInfo().getMenuElem(3).setHeightE(elementH2);
         menus.getInGame_CivInfo().getMenuElem(4).setPosY(menus.getInGame_CivInfo().getMenuElem(2).getPosY() + PADD * 2 + elementH2 * 2);
         menus.getInGame_CivInfo().getMenuElem(4).setHeightE(elementH2);
      } else {
         menus.getInGame_CivInfo().getMenuElem(3).setHeightE(PADD * 4 + TEXT_HEIGHT_DEFAULT);
         int elementH2 = (menus.getInGame_CivInfo().getHeightM() - menus.getInGame_CivInfo().getMenuElem(2).getPosY() * 2 - PADD * 4) / 3;
         menus.getInGame_CivInfo().getMenuElem(1).setPosY(menus.getInGame_CivInfo().getMenuElem(2).getPosY());
         menus.getInGame_CivInfo().getMenuElem(1).setHeightE(elementH2);
         menus.getInGame_CivInfo().getMenuElem(3).setPosY(menus.getInGame_CivInfo().getMenuElem(2).getPosY() + PADD + elementH2);
         menus.getInGame_CivInfo().getMenuElem(3).setHeightE(elementH2);
      }

      long civPopulation = 0L;
      long civEconomy = 0L;

      try {
         int nLargestCity = 0;
         if (core.getCiv(activeCivInfoId).getNumOfProvs() > 0) {
            nLargestCity = -1;
            civPopulation += core.getProv(core.getCiv(activeCivInfoId).getProvID(0)).getPop().getPops();
            civEconomy += core.getProv(core.getCiv(activeCivInfoId).getProvID(0)).getEco();

            for (int i = 1; i < core.getCiv(activeCivInfoId).getNumOfProvs(); i++) {
               civPopulation += core.getProv(core.getCiv(activeCivInfoId).getProvID(i)).getPop().getPops();
               civEconomy += core.getProv(core.getCiv(activeCivInfoId).getProvID(i)).getEco();
               if (nLargestCity < 0
                  || core.getProv(nLargestCity).getPop().getPops() < core.getProv(core.getCiv(activeCivInfoId).getProvID(i)).getPop().getPops()) {
                  nLargestCity = core.getCiv(activeCivInfoId).getProvID(i);
               }
            }
         }

         if (FOG_OF_WAR == 2) {
            if (core.getPlayer(PLAYER_TURN_ID).getMetProv(nLargestCity)) {
               menus.getInGameCivStats()
                  .getMenuElem(5)
                  .setTextE(
                     core.getProv(nLargestCity).getCitiesSize() > 0 ? core.getProv(nLargestCity).getCit(0).getCityName() : core.getProv(nLargestCity).getName()
                  );
               menus.getInGameCivStats().getMenuElem(5).setCurr(nLargestCity);
            } else {
               menus.getInGameCivStats().getMenuElem(5).setTextE(lang.get("NoData"));
               menus.getInGameCivStats().getMenuElem(5).setCurr(-1);
            }
         } else {
            menus.getInGameCivStats()
               .getMenuElem(5)
               .setTextE(
                  core.getProv(nLargestCity).getCitiesSize() > 0 ? core.getProv(nLargestCity).getCit(0).getCityName() : core.getProv(nLargestCity).getName()
               );
            menus.getInGameCivStats().getMenuElem(5).setCurr(nLargestCity);
         }
      } catch (Exception ex) {
         menus.getInGameCivStats().getMenuElem(5).setTextE(lang.get("NoData"));
         menus.getInGameCivStats().getMenuElem(5).setCurr(-1);
      }

      if (civPopulation >= 1000000L) {
         menus.getInGameCivStats().getMenuElem(1).setTextE("" + getNumber_SHORT(civPopulation));
      } else {
         menus.getInGameCivStats().getMenuElem(1).setTextE("" + getNumberWthSpaces("" + civPopulation));
      }

      try {
         if (FOG_OF_WAR == 2) {
            if (core.getPlayer(PLAYER_TURN_ID).getMetProv(core.getCiv(activeCivInfoId).getCapitalProvID())) {
               menus.getInGameCivStats()
                  .getMenuElem(3)
                  .setTextE(
                     ""
                        + (
                           core.getProv(core.getCiv(activeCivInfoId).getCapitalProvID()).getCitiesSize() > 0
                              ? core.getProv(core.getCiv(activeCivInfoId).getCapitalProvID()).getCit(0).getCityName()
                              : core.getProv(core.getCiv(activeCivInfoId).getCapitalProvID()).getName()
                        )
                  );
            } else {
               menus.getInGameCivStats().getMenuElem(3).setTextE(lang.get("NoData"));
               menus.getInGameCivStats().getMenuElem(3).setCurr(-1);
            }
         } else {
            menus.getInGameCivStats()
               .getMenuElem(3)
               .setTextE(
                  ""
                     + (
                        core.getProv(core.getCiv(activeCivInfoId).getCapitalProvID()).getCitiesSize() > 0
                           ? core.getProv(core.getCiv(activeCivInfoId).getCapitalProvID()).getCit(0).getCityName()
                           : core.getProv(core.getCiv(activeCivInfoId).getCapitalProvID()).getName()
                     )
               );
         }
      } catch (Exception ex) {
         menus.getInGameCivStats().getMenuElem(3).setTextE(lang.get("NoData"));
         menus.getInGameCivStats().getMenuElem(3).setCurr(-1);
      }

      if (!GameValues.gvInGame.CIV_INFO_POP_GRAPH) {
         menus.getInGameCivStats().getMenuElem(6).setVisibleE(false);
      } else {
         List<Integer> nCivs = new ArrayList<>();
         List<Integer> nData = new ArrayList<>();
         boolean addNewData = true;

         for (int i = 0; i < core.getCiv(activeCivInfoId).getNumOfProvs(); i++) {
            for (int j = 0; j < core.getProv(core.getCiv(activeCivInfoId).getProvID(i)).getPop().getNatsSize(); j++) {
               addNewData = true;

               for (int k = 0; k < nCivs.size(); k++) {
                  if (nCivs.get(k) == core.getProv(core.getCiv(activeCivInfoId).getProvID(i)).getPop().getCivID(j)) {
                     addNewData = false;
                     nData.set(k, nData.get(k) + core.getProv(core.getCiv(activeCivInfoId).getProvID(i)).getPop().getPopulationID(j));
                     break;
                  }
               }

               if (addNewData) {
                  nCivs.add(core.getProv(core.getCiv(activeCivInfoId).getProvID(i)).getPop().getCivID(j));
                  nData.add(core.getProv(core.getCiv(activeCivInfoId).getProvID(i)).getPop().getPopulationID(j));
               }
            }
         }

         if (nCivs.isEmpty()) {
            nCivs.add(activeCivInfoId);
            nData.add(1);
         }

         addNewData = menus.getInGameCivStats().getMenuElem(6).getIsInView();
         menus.getInGameCivStats()
            .setMenuElem(
               6,
               new Graph_Circle(menus.getInGameCivStats().getMenuElem(6).getPosXE(), menus.getInGameCivStats().getMenuElem(6).getPosY(), nData, nCivs, null) {
                  @Override
                  public void buildElemHover() {
                     this.menuElemHover = CFG.core.getHover_PopulationOfCiv(CFG.getActiveCivInfoId());
                  }
               }
            );
         menus.getInGameCivStats().getMenuElem(6).setIsInView(addNewData);
      }

      menus.getInGameCivStats().getMenuElem(7).setTextE("" + getPrecision2(gameAction.getCivMovementPoints(activeCivInfoId) / 10.0F, 10));
      menus.getInGameCivStats().getMenuElem(8).setTextE("" + (int)(core.getCiv(activeCivInfoId).getTechLevel() * 100.0F) / 100.0F);
      menus.getInGameCivStats().getMenuElem(10).setTextE("" + getNumber_SHORT(civEconomy));
      menus.getInGameCivStats().getMenuElem(11).setCurr(core.getCiv(activeCivInfoId).getHappiness());
      menus.getInGameCivStats().getMenuElem(15).setCurr(core.getCiv(activeCivInfoId).civGD.iNukes);
      menus.getInGameCivStats().getMenuElem(15).setPosX(menus.getInGameCivStats().getMenuElem(11).getPosXE() - PADD);
      menus.getInGameCivStats().getMenuElem(15).setVisibleE(core.getCiv(activeCivInfoId).civGD.iNukes > 0);
      menus.getInGameCivStats().getMenuElem(13).setCurr((int)(core.getCiv(activeCivInfoId).getStabilityCiv() * 100.0F));
      if (core.getCiv(activeCivInfoId).getIsPartOfHolyRomanEmpire()) {
         if (hreMgr.getHRE().getIsEmperor(activeCivInfoId)) {
            menus.getInGameCivStats().getMenuElem(12).setCurr(-1);
            menus.getInGameCivStats().getMenuElem(12).setTextE(lang.get("Emperor"));
         } else if (hreMgr.getHRE().getIsElector(activeCivInfoId)) {
            menus.getInGameCivStats().getMenuElem(12).setCurr(core.getCiv(activeCivInfoId).getIdeology());
            menus.getInGameCivStats().getMenuElem(12).setTextE(lang.get("Elector"));
         } else {
            menus.getInGameCivStats().getMenuElem(12).setCurr(core.getCiv(activeCivInfoId).getIdeology());
            menus.getInGameCivStats().getMenuElem(12).setTextE(lang.get("Prince"));
         }
      } else {
         menus.getInGameCivStats().getMenuElem(12).setCurr(core.getCiv(activeCivInfoId).getIdeology());
         menus.getInGameCivStats().getMenuElem(12).setTextE("" + ideologiesMgr.getIdeologyID(core.getCiv(activeCivInfoId).getIdeology()).getName());
      }

      menus.getInGameCivStats().getMenuElem(14).setCurr(core.getCiv(activeCivInfoId).getReligionID());
      menus.getInGameCivStats().getMenuElem(14).setTextE("" + religionManager.getReligion(core.getCiv(activeCivInfoId).getReligionID()).getName());
      menus.rebuildInGame_Civ_Info_Diplomacy();
      menus.setVisible_InGame_Civ_Decisions(core.getPlayer(PLAYER_TURN_ID).getCivId() == activeCivInfoId);
      if (menus.getVisible_InGame_Civ_Opinions()) {
         menus.rebuildInGame_Civ_Opinions();
      }

      menus.getInGameCivStats().getMenuElem(0).setVisibleE(false);
      menus.getInGameCivStats().getMenuElem(2).setVisibleE(false);
      menus.getInGameCivStats().getMenuElem(4).setVisibleE(false);
   }

   public static final void updateCreateAVassalCivInfo() {
      if (createVassalData.sCivTag != null) {
         menus.getCreateAVassal_Info().getMenuElem(0).setTextE(lang.getCiv(createVassalData.sCivTag));
      }

      menus.getCreateAVassal_Info().getMenuElem(2).setCurr(core.getProvSelected().getProvSize());
      int tempPopulation = 0;

      for (int i = 0; i < core.getProvSelected().getProvSize(); i++) {
         tempPopulation += core.getProv(core.getProvSelected().getProv(i)).getPop().getPops();
      }

      menus.getCreateAVassal_Stats().getMenuElem(1).setTextE("" + getNumberWthSpaces("" + tempPopulation));
      if (createVassalData.iCapitalProvinceID >= 0) {
         menus.getCreateAVassal_Stats()
            .getMenuElem(3)
            .setTextE(
               ""
                  + (
                     core.getProv(createVassalData.iCapitalProvinceID).getCitiesSize() > 0
                        ? core.getProv(createVassalData.iCapitalProvinceID).getCit(0).getCityName()
                        : core.getProv(createVassalData.iCapitalProvinceID).getName()
                  )
            );
      } else {
         menus.getCreateAVassal_Stats().getMenuElem(3).setTextE("-");
      }

      int nLargestCity = -1;
      if (core.getProvSelected().getProvSize() > 0) {
         nLargestCity = 0;

         for (int i = 1; i < core.getProvSelected().getProvSize(); i++) {
            if (core.getProv(core.getProvSelected().getProv(nLargestCity)).getPop().getPops()
               < core.getProv(core.getProvSelected().getProv(i)).getPop().getPops()) {
               nLargestCity = i;
            }
         }
      }

      if (nLargestCity >= 0) {
         menus.getCreateAVassal_Stats()
            .getMenuElem(5)
            .setTextE(
               core.getProv(core.getProvSelected().getProv(nLargestCity)).getCitiesSize() > 0
                  ? core.getProv(core.getProvSelected().getProv(nLargestCity)).getCit(0).getCityName()
                  : core.getProv(core.getProvSelected().getProv(nLargestCity)).getName()
            );
         menus.getCreateAVassal_Stats().getMenuElem(5).setCurr(core.getProvSelected().getProv(nLargestCity));
      } else {
         menus.getCreateAVassal_Stats().getMenuElem(5).setTextE("-");
         menus.getCreateAVassal_Stats().getMenuElem(5).setCurr(-1);
      }

      List<Integer> nCivs = new ArrayList<>();
      List<Integer> nData = new ArrayList<>();
      boolean addNewData = true;
      if (core.getProvSelected().getProvSize() > 0) {
         for (int i = 0; i < core.getProvSelected().getProvSize(); i++) {
            for (int j = 0; j < core.getProv(core.getProvSelected().getProv(i)).getPop().getNatsSize(); j++) {
               addNewData = true;

               for (int k = 0; k < nCivs.size(); k++) {
                  if (nCivs.get(k) == core.getProv(core.getProvSelected().getProv(i)).getPop().getCivID(j)) {
                     addNewData = false;
                     nData.set(k, nData.get(k) + core.getProv(core.getProvSelected().getProv(i)).getPop().getPopulationID(j));
                     break;
                  }
               }

               if (addNewData) {
                  nCivs.add(core.getProv(core.getProvSelected().getProv(i)).getPop().getCivID(j));
                  nData.add(core.getProv(core.getProvSelected().getProv(i)).getPop().getPopulationID(j));
               }
            }
         }
      } else {
         nCivs.add(core.getPlayer(PLAYER_TURN_ID).getCivId());
         nData.add(1);
      }

      addNewData = menus.getCreateAVassal_Stats().getMenuElem(6).getIsInView();
      menus.getCreateAVassal_Stats()
         .setMenuElem(
            6,
            new Graph_Circle(
               menus.getCreateAVassal_Stats().getMenuElem(6).getPosXE(), menus.getCreateAVassal_Stats().getMenuElem(6).getPosY(), nData, nCivs, null
            ) {
               @Override
               public void buildElemHover() {
                  this.menuElemHover = CFG.core.getHover_PopulationOfCiv_CreateAVassal();
               }
            }
         );
      menus.getCreateAVassal_Stats().getMenuElem(6).setIsInView(addNewData);
      menus.getCreateAVassal_Stats()
         .getMenuElem(8)
         .setTextE(
            ""
               + (int)(core.getCiv(core.getPlayer(PLAYER_TURN_ID).getCivId()).getTechLevel() * GameValues.gvVassal.RELEASE_VASSAL_PERC_OF_TECH_BASE * 100.0F)
                  / 100.0F
         );
      int tempEconomy = 0;

      for (int i = 0; i < core.getProvSelected().getProvSize(); i++) {
         tempEconomy += core.getProv(core.getProvSelected().getProv(i)).getEco();
      }

      menus.getCreateAVassal_Stats().getMenuElem(10).setTextE("" + getNumberWthSpaces("" + tempEconomy));
      if (core.getProvSelected().getProvSize() > 0) {
         float tHappiness = 0.0F;

         for (int i = 0; i < core.getProvSelected().getProvSize(); i++) {
            tHappiness += core.getProv(core.getProvSelected().getProvSize()).getHappi() * 100.0F;
         }

         menus.getCreateAVassal_Stats().getMenuElem(11).setCurr((int)(tHappiness / core.getProvSelected().getProvSize()));
      } else {
         menus.getCreateAVassal_Stats().getMenuElem(11).setCurr(0);
      }

      if (createVassalData.sCivTag != null) {
         menus.getCreateAVassal_Stats().getMenuElem(12).setCurr(ideologiesMgr.getIdeologyID(createVassalData.sCivTag));
         menus.getCreateAVassal_Stats().getMenuElem(12).setTextE(ideologiesMgr.getIdeologyID(ideologiesMgr.getIdeologyID(createVassalData.sCivTag)).getName());
      } else {
         menus.getCreateAVassal_Stats().getMenuElem(12).setCurr(core.getCiv(core.getPlayer(PLAYER_TURN_ID).getCivId()).getIdeology());
         menus.getCreateAVassal_Stats()
            .getMenuElem(12)
            .setTextE(ideologiesMgr.getIdeologyID(core.getCiv(core.getPlayer(PLAYER_TURN_ID).getCivId()).getIdeology()).getName());
      }
   }

   public static final void disposeActiveCivLeader() {
      try {
         loadedLeader = "";
         leaderFrameID = 0;
         leaderFrameSize = 0;
         leaderTime = currentTimeMillis;

         for (int i = 0; i < activeCivLeader.size(); i++) {
            activeCivLeader.get(i).getTexture().dispose();
         }

         activeCivLeader.clear();
      } catch (RuntimeException ex) {
         exceptionStack(ex);
      } catch (Exception ex) {
         exceptionStack(ex);
      }
   }

   public static final void disposeActiveCivFlagD() {
      try {
         if (activeCivFlag != null) {
            activeCivFlag.getTexture().dispose();
            activeCivFlag = null;
            activeCivInfoId = 0;
         }
      } catch (Exception ex) {
         exceptionStack(ex);
      }
   }

   public static final Image getActiveCivFlag() {
      return activeCivFlag == null ? core.getCiv(activeCivInfoId).getFlagC() : activeCivFlag;
   }

   public static final String getPercentageOld(int nA, int nB, int nPrecision) {
      float nOut = (float)nA / nB * 100.0F;
      return nOut - Math.floor(nOut) == 0.0 ? "" + (int)nOut : ("" + nOut).substring(0, Math.min(nPrecision, ("" + nOut).length()));
   }

   public static final String getPercentage2Old(int nA, int nB, int nPrecision) {
      String sOut = "" + (float)((int)((float)nA / nB * 100.0F * nPrecision)) / nPrecision;

      try {
         while (sOut.length() > 1 && sOut.indexOf(46) >= 0 && sOut.charAt(sOut.length() - 1) == '0') {
            sOut = sOut.substring(0, sOut.length() - 2);
         }

         if (sOut.indexOf(46) == sOut.length() - 1) {
            return sOut.substring(0, sOut.length() - 2);
         }
      } catch (Exception var5) {
      }

      return sOut;
   }

   public static final String getPercentage2Old(float nA, float nB, int nPrecision) {
      String sOut = "" + (float)((int)(nA / nB * 100.0F * nPrecision)) / nPrecision;

      try {
         while (sOut.length() > 1 && sOut.indexOf(46) >= 0 && sOut.charAt(sOut.length() - 1) == '0') {
            sOut = sOut.substring(0, sOut.length() - 2);
         }

         if (sOut.indexOf(46) == sOut.length() - 1) {
            return sOut.substring(0, sOut.length() - 2);
         }
      } catch (Exception var5) {
      }

      return sOut;
   }

   public static final String getPercentage_Max100(int nA, int nB, int nPrecision) {
      float nOut = (float)nA / nB * 100.0F;
      if (nOut > 100.0F) {
         nOut = 100.0F;
      }

      return nOut - Math.floor(nOut) == 0.0 ? "" + (int)nOut : ("" + nOut).substring(0, Math.min(nPrecision, ("" + nOut).length()));
   }

   public static final String getPercentageOld(float nA, float nB, int nPrecision) {
      float nOut = nA / nB * 100.0F;
      if (nOut > 100.0F) {
         nOut = 100.0F;
      }

      return ("" + nOut).substring(0, Math.min(nPrecision, ("" + nOut).length()));
   }

   public static final String getPrecision2(float nPercentage, int nPrecision) {
      String sOut = "" + (float)((int)(nPercentage * nPrecision)) / nPrecision;

      try {
         while (sOut.length() > 1 && sOut.indexOf(46) >= 0 && sOut.charAt(sOut.length() - 1) == '0') {
            sOut = sOut.substring(0, sOut.length() - 2);
         }

         if (sOut.indexOf(46) == sOut.length() - 1) {
            return sOut.substring(0, sOut.length() - 2);
         }
      } catch (Exception var4) {
      }

      return sOut;
   }

   public static final String getPrecision2(double nPercentage, int nPrecision) {
      String sOut = "" + (float)((int)(nPercentage * nPrecision)) / nPrecision;

      try {
         while (sOut.length() > 1 && sOut.indexOf(46) >= 0 && sOut.charAt(sOut.length() - 1) == '0') {
            sOut = sOut.substring(0, sOut.length() - 2);
         }

         if (sOut.indexOf(46) == sOut.length() - 1) {
            return sOut.substring(0, sOut.length() - 2);
         }
      } catch (Exception var5) {
      }

      return sOut;
   }

   public static final String getPercentage_Max100(float nA, float nB, int nPrecision) {
      float nOut = nA / nB;
      return ("" + nOut).substring(0, Math.min(nPrecision, ("" + nOut).length()));
   }

   public static final String getPercentage_Max100_X100(float nA, float nB, int nPrecision) {
      float nOut = nA / nB * 100.0F;
      return ("" + nOut).substring(0, Math.min(nPrecision, ("" + nOut).length()));
   }

   public static final int getMetersToFeet(int nValue) {
      return (int)(nValue * 3.2808F);
   }

   public static final String getNumberWthSpaces(String nValue) {
      String nOut = "";

      for (int i = nValue.length(); i > 0; i -= 3) {
         nOut = " " + nValue.substring(i - 3 > 0 ? i - 3 : 0, i) + nOut;
      }

      return nOut.charAt(0) == ' ' ? nOut.substring(1, nOut.length()) : nOut;
   }

   public static final String getNumber_SHORT(int nValue) {
      if (nValue < 1000) {
         return "" + nValue;
      }

      if (nValue < 1000000) {
         String outValue = "" + nValue / 1000.0F;

         try {
            return ""
               + (
                  outValue.charAt(outValue.indexOf(".") + 1) == '0'
                     ? "" + nValue / 1000 + lang.get("Value_Thousand")
                     : outValue.substring(0, outValue.indexOf(".") + 2) + lang.get("Value_Thousand")
               );
         } catch (IndexOutOfBoundsException ex) {
            return "" + nValue / 1000 + lang.get("Value_Thousand");
         }
      } else {
         String outValue = "" + nValue / 1000000.0F;

         try {
            return ""
               + (
                  outValue.charAt(outValue.indexOf(".") + 1) == '0'
                     ? "" + nValue / 1000 + lang.get("Value_Million")
                     : outValue.substring(0, outValue.indexOf(".") + 2) + lang.get("Value_Million")
               );
         } catch (IndexOutOfBoundsException ex) {
            return "" + nValue / 1000 + lang.get("Value_Million");
         }
      }
   }

   public static String getNumber_SHORT_ARMY(int nValue) {
      if (nValue < settingsGD.SHORTEN_ARMY_OVER) {
         return "" + nValue;
      }

      if (nValue < 1000000) {
         String outValue = "" + nValue / 1000.0F;

         try {
            return ""
               + (
                  outValue.charAt(outValue.indexOf(".") + 1) == '0'
                     ? "" + nValue / 1000 + lang.get("Value_Thousand")
                     : outValue.substring(0, outValue.indexOf(".") + 2) + lang.get("Value_Thousand")
               );
         } catch (IndexOutOfBoundsException ex) {
            return "" + nValue / 1000 + lang.get("Value_Thousand");
         }
      } else {
         String outValue = "" + nValue / 1000000.0F;

         try {
            return ""
               + (
                  outValue.charAt(outValue.indexOf(".") + 1) == '0'
                     ? "" + nValue / 1000 + lang.get("Value_Million")
                     : outValue.substring(0, outValue.indexOf(".") + 2) + lang.get("Value_Million")
               );
         } catch (IndexOutOfBoundsException ex) {
            return "" + nValue / 1000 + lang.get("Value_Million");
         }
      }
   }

   public static String getNumber_SHORT(long nValue) {
      if (nValue < 1000L) {
         return "" + nValue;
      }

      if (nValue < 1000000L) {
         float thousands = (float)nValue / 1000.0F;
         String outValue = String.format("%.1f", thousands);
         if (outValue.endsWith(".0")) {
            outValue = outValue.substring(0, outValue.length() - 2);
         }

         return outValue.replace(',', '.') + lang.get("Value_Thousand");
      } else {
         float millions = (float)nValue / 1000000.0F;
         String outValue = String.format("%.1f", millions);
         if (outValue.endsWith(".0")) {
            outValue = outValue.substring(0, outValue.length() - 2);
         }

         return outValue.replace(',', '.') + lang.get("Value_Million");
      }
   }

   public static final int getHappinessImage(int nHappinesss) {
      return nHappinesss > 60 ? Images.happiness : (nHappinesss > 35 ? Images.happiness1 : Images.happiness2);
   }

   public static void drLOA(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, int nHeight, float nProgress, String extraText) {
      if (nProgress > 1.0F) {
         nProgress = 1.0F;
      } else if (nProgress < 0.0F) {
         nProgress = 0.0F;
      }

      if (System.currentTimeMillis() - 2500L > loaTM) {
         try {
            sLOATXT = lang.getLOA("L" + oR.nextInt(lang.iLNOT)) + "..";
            loaTM = System.currentTimeMillis();
            glyphLay.setText(fontMain.get(FONT_BOLD), sLOATXT);
            iLOADW = (int)glyphLay.width;
            iLOAH = (int)glyphLay.height;
         } catch (Exception ex) {
            exceptionStack(ex);
         }
      }

      if (PRT == 0L) {
         PRT = System.currentTimeMillis();
      }

      if (System.currentTimeMillis() < PRT + 6500L) {
         int tH = TEXT_HEIGHT_DEFAULT * 3 + PADD * 8;
         int tY = GAMEHEIGHT / 2 - tH / 2;
         oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.2F));
         IMGManager.getIMG(Images.pix255).draw(oSB, 0, tY, GAMEWIDTH, tH);
         oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.2F));
         IMGManager.getIMG(Images.line32Off1).draw(oSB, 0, tY, GAMEWIDTH, tH);
         oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.6F));
         IMGManager.getIMG(Images.gradient).draw(oSB, 0, tY, GAMEWIDTH, PADD);
         IMGManager.getIMG(Images.gradient).draw(oSB, 0, tY + tH - PADD, GAMEWIDTH, PADD, false, true);
         oSB.setColor(new Color(COLOR_CREATE_NEW_GAME_BOX_PLAYERS.r, COLOR_CREATE_NEW_GAME_BOX_PLAYERS.g, COLOR_CREATE_NEW_GAME_BOX_PLAYERS.b, 0.85F));
         IMGManager.getIMG(Images.pix255).draw(oSB, 0, tY + 1, GAMEWIDTH, 1);
         IMGManager.getIMG(Images.pix255).draw(oSB, 0, tY + tH - 2, GAMEWIDTH, 1);
         oSB.setColor(0.0F, 0.0F, 0.0F, 0.325F);
         IMGManager.getIMG(Images.pix255).draw(oSB, 0, tY, GAMEWIDTH, 1);
         IMGManager.getIMG(Images.pix255).draw(oSB, 0, tY + tH - 1, GAMEWIDTH, 1);
         oSB.setColor(Color.WHITE);
         drawTextDefault(oSB, gLG(), GAMEWIDTH / 2 - iJGW / 2, tY + PADD * 2 + PADD / 2, COLOR_HOVER_TITLE);
         drawTextDefault(oSB, "presents", GAMEWIDTH / 2 - iJGPW / 2, tY + TEXT_HEIGHT_DEFAULT + PADD * 3 + PADD / 2, COLOR_HOVER_TITLE);
         drawTextDefault(
            oSB,
            "Age of History 2: Definitive Edition",
            GAMEWIDTH / 2 - iDXW / 2,
            tY + TEXT_HEIGHT_DEFAULT * 2 + PADD * 5 + PADD / 2,
            COLOR_TEXT_NUM_OF_PROVINCES
         );
         oSB.setColor(Color.WHITE);
      }

      oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.2F));
      IMGManager.getIMG(Images.gradientXY).draw(oSB, nPosX, nPosY - PADD, nWidth, PADD);
      IMGManager.getIMG(Images.gradientXY).draw(oSB, nPosX, nPosY + nHeight, nWidth, PADD, false, true);
      oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.35F));
      Renderer.drawBox2(oSB, Images.statsRectBG, nPosX, nPosY, nWidth, nHeight, 1.0F);
      oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.35F));
      Renderer.drawBox2(oSB, Images.statsRectBG, nPosX + 3, nPosY + 3, (int)((nWidth - 6) * nProgress), nHeight - 6, 1.0F);
      oSB.setColor(new Color(COLOR_CREATE_NEW_GAME_BOX_PLAYERS.r, COLOR_CREATE_NEW_GAME_BOX_PLAYERS.g, COLOR_CREATE_NEW_GAME_BOX_PLAYERS.b, 0.85F));
      Renderer.drawBox2(oSB, Images.statsRectBGBorder, nPosX + 1, nPosY + 1, nWidth - 2, nHeight - 2, 1.0F);
      oSB.setColor(Color.WHITE);
      Renderer.drawTextWithShadow(
         oSB,
         FONT_BOLD,
         sLOATXT,
         nPosX + nWidth / 2 - iLOADW / 2,
         nPosY + (nHeight - iLOAH) / 2,
         new Color(COLOR_HOVER_TITLE.r, COLOR_HOVER_TITLE.g, COLOR_HOVER_TITLE.b, 1.0F)
      );
      Renderer.drawTextWithShadow(
         oSB,
         FONT_REGULAR_SMALL,
         sLoading + " " + (int)(nProgress * 100.0F) + "%" + extraText,
         nPosX + PADD * 2,
         nPosY - PADD - TEXT_HEIGHT_DEFAULT_SMALL,
         new Color(COLOR_HOVER_TITLE.r, COLOR_HOVER_TITLE.g, COLOR_HOVER_TITLE.b, 1.0F)
      );
      oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.35F));
      IMGManager.getIMG(Images.gameLogo)
         .draw2O(
            oSB,
            nPosX + nWidth - PADD * 2 - IMGManager.getIMG(Images.gameLogo).getWidth(),
            nPosY - PADD * 2 - IMGManager.getIMG(Images.gameLogo).getHeight() * 2,
            IMGManager.getIMG(Images.gameLogo).getWidth(),
            IMGManager.getIMG(Images.gameLogo).getHeight()
         );
      oSB.setColor(Color.WHITE);
      IMGManager.getIMG(Images.gameLogo)
         .draw2O(
            oSB,
            nPosX + nWidth - PADD * 2 - IMGManager.getIMG(Images.gameLogo).getWidth(),
            nPosY - PADD * 2 - IMGManager.getIMG(Images.gameLogo).getHeight() * 2,
            (int)(IMGManager.getIMG(Images.gameLogo).getWidth() * nProgress),
            IMGManager.getIMG(Images.gameLogo).getHeight()
         );
      oSB.setColor(Color.WHITE);
   }

   public static final boolean compareAlphabetic_TwoString(String a, String b) {
      for (int i = 0; i < a.length() && i < b.length(); i++) {
         if (a.charAt(i) < b.charAt(i)) {
            return false;
         }

         if (a.charAt(i) != b.charAt(i)) {
            return true;
         }
      }

      return false;
   }

   public static void clCPNC() {
      pNCI.clear();
      pNC.clear();
      cNCI.clear();
      cNC.clear();
   }

   public static void aPNC(int id, String name) {
      for (int i = 0; i < pNCI.size(); i++) {
         if (pNCI.get(i) == id) {
            pNC.set(i, name);
            return;
         }
      }

      pNCI.add(id);
      pNC.add(name);
   }

   public static void aCNC(int id, String name) {
      for (int i = 0; i < cNCI.size(); i++) {
         if (cNCI.get(i) == id) {
            cNC.set(i, name);
            return;
         }
      }

      cNCI.add(id);
      cNC.add(name);
   }

   public static boolean getIsInFormableCiv(int nProvinceID) {
      try {
         for (int i = 0; i < formableCivs_GameData.getProvincesSize(); i++) {
            if (formableCivs_GameData.getProvinceID(i) == nProvinceID) {
               return true;
            }
         }
      } catch (Exception ex) {
         if (LOGs) {
            exceptionStack(ex);
         }
      }

      return false;
   }

   public static final String getContinentDataName(String sTag) {
      try {
         FileHandle file = FileManager.loadFile("map/data/continents/packges_data/" + sTag);
         Continent_GameData tempContinentGameData = (Continent_GameData)deserialize(file.readBytes());
         return tempContinentGameData.getName();
      } catch (Exception var3) {
         return sTag;
      }
   }

   public static final String getRegionDataName(String sTag) {
      try {
         FileHandle file = FileManager.loadFile("map/data/regions/packges_data/" + sTag);
         Region_GameData tempRegionGameData = (Region_GameData)deserialize(file.readBytes());
         return tempRegionGameData.getName();
      } catch (Exception var3) {
         return sTag;
      }
   }

   public static final Color getContinentDataColor(String sTag) {
      try {
         FileHandle file = FileManager.loadFile("map/data/continents/packges_data/" + sTag);
         Continent_GameData tempContinentGameData = (Continent_GameData)deserialize(file.readBytes());
         return new Color(tempContinentGameData.getR(), tempContinentGameData.getG(), tempContinentGameData.getB(), 0.7F);
      } catch (Exception var3) {
         return new Color(1.0F, 1.0F, 1.0F, 0.7F);
      }
   }

   public static final Color getRegionDataColor(String sTag) {
      try {
         FileHandle file = FileManager.loadFile("map/data/regions/packges_data/" + sTag);
         Region_GameData tempRegionGameData = (Region_GameData)deserialize(file.readBytes());
         return new Color(tempRegionGameData.getR(), tempRegionGameData.getG(), tempRegionGameData.getB(), 0.45F);
      } catch (Exception var3) {
         return new Color(1.0F, 1.0F, 1.0F, 0.45F);
      }
   }

   public static final String getPackageContinentDataName(String sTag) {
      try {
         FileHandle file = FileManager.loadFile("map/data/continents/packges/" + sTag);
         Package_ContinentsData tempPackageContinentGameData = (Package_ContinentsData)deserialize(file.readBytes());
         return tempPackageContinentGameData.getPackageName();
      } catch (Exception var3) {
         return sTag;
      }
   }

   public static final String getPackageRegionDataName(String sTag) {
      try {
         FileHandle file = FileManager.loadFile("map/data/regions/packges/" + sTag);
         Package_RegionsData tempPackageRegionsGameData = (Package_RegionsData)deserialize(file.readBytes());
         return tempPackageRegionsGameData.getPackageName();
      } catch (Exception var3) {
         return sTag;
      }
   }

   public static final String getPackageDiplomacyColorsDataName(String sTag) {
      try {
         FileHandle file = FileManager.loadFile("game/diplomacy_colors/packages/" + sTag);
         DiplomacyColors_GameData2 tempPackageGameData = (DiplomacyColors_GameData2)deserialize(file.readBytes());
         return tempPackageGameData.getName();
      } catch (Exception var3) {
         return sTag;
      }
   }

   public static final String getPackageContinentData_AllNames(String sTag) {
      try {
         FileHandle file = FileManager.loadFile("map/data/continents/packges/" + sTag);
         Package_ContinentsData tempPackageContinentGameData = (Package_ContinentsData)deserialize(file.readBytes());
         String tempOutput = "";

         for (int i = 0; i < tempPackageContinentGameData.getContinentsTagsSize(); i++) {
            tempOutput = tempOutput
               + getContinentDataName(tempPackageContinentGameData.getContinentTag(i))
               + (i < tempPackageContinentGameData.getContinentsTagsSize() - 1 ? ", " : "");
         }

         return tempOutput;
      } catch (Exception var5) {
         return lang.get("Error");
      }
   }

   public static final void drawVersionLB(SpriteBatch oSB, int iTranslateX) {
      Renderer.drawText(
         oSB,
         FONT_REGULAR_SMALL,
         sVERSION + ": " + "2.01 Definitive Edition",
         PADD + iTranslateX,
         GAMEHEIGHT - PADD - TEXT_HEIGHT_DEFAULT_SMALL,
         new Color(1.0F, 1.0F, 1.0F, 0.25F)
      );
   }

   public static final String getPackageRegionsData_AllNames(String sTag) {
      try {
         FileHandle file = FileManager.loadFile("map/data/regions/packges/" + sTag);
         Package_RegionsData tempPackageRegionGameData = (Package_RegionsData)deserialize(file.readBytes());
         String tempOutput = "";

         for (int i = 0; i < tempPackageRegionGameData.getRegionsTagsSize(); i++) {
            tempOutput = tempOutput
               + getRegionDataName(tempPackageRegionGameData.getRegionTag(i))
               + (i < tempPackageRegionGameData.getRegionsTagsSize() - 1 ? ", " : "");
         }

         return tempOutput;
      } catch (Exception var5) {
         return lang.get("Error");
      }
   }

   public static final void drawJakowskiGamesRIGHT_BOT(SpriteBatch oSB, int iTranslateX, float nPerc) {
      Renderer.drawText(
         oSB,
         FONT_REGULAR_SMALL,
         gLG(),
         GAMEWIDTH - PADD - iJGW + iTranslateX,
         GAMEHEIGHT - TEXT_HEIGHT_DEFAULT_SMALL - PADD,
         new Color(1.0F, 1.0F, 1.0F, 0.25F)
      );
   }

   public static final Color getGrowthRateColor(int nGrowthRate, float nAlpha) {
      switch (nGrowthRate / 10) {
         case 0:
            return getColorStep(COLOR_GROWTH_RATE[0], COLOR_GROWTH_RATE[1], nGrowthRate % 10, 10, nAlpha);
         case 1:
            return getColorStep(COLOR_GROWTH_RATE[1], COLOR_GROWTH_RATE[2], nGrowthRate % 10, 10, nAlpha);
         case 2:
            return getColorStep(COLOR_GROWTH_RATE[2], COLOR_GROWTH_RATE[3], nGrowthRate % 10, 10, nAlpha);
         case 3:
            return getColorStep(COLOR_GROWTH_RATE[3], COLOR_GROWTH_RATE[4], nGrowthRate % 10, 10, nAlpha);
         case 4:
            return getColorStep(COLOR_GROWTH_RATE[4], COLOR_GROWTH_RATE[5], nGrowthRate % 10, 10, nAlpha);
         case 5:
            return getColorStep(COLOR_GROWTH_RATE[5], COLOR_GROWTH_RATE[6], nGrowthRate % 10, 10, nAlpha);
         case 6:
            return getColorStep(COLOR_GROWTH_RATE[6], COLOR_GROWTH_RATE[7], nGrowthRate % 10, 10, nAlpha);
         case 7:
            return getColorStep(COLOR_GROWTH_RATE[7], COLOR_GROWTH_RATE[8], nGrowthRate % 10, 10, nAlpha);
         case 8:
            return getColorStep(COLOR_GROWTH_RATE[8], COLOR_GROWTH_RATE[9], nGrowthRate % 10, 10, nAlpha);
         case 9:
            return getColorStep(COLOR_GROWTH_RATE[9], COLOR_GROWTH_RATE[10], nGrowthRate % 10, 10, nAlpha);
         case 10:
            return new Color(
               COLOR_GROWTH_RATE[COLOR_GROWTH_RATE.length - 1].r,
               COLOR_GROWTH_RATE[COLOR_GROWTH_RATE.length - 1].g,
               COLOR_GROWTH_RATE[COLOR_GROWTH_RATE.length - 1].b,
               nAlpha
            );
         default:
            return new Color(
               COLOR_GROWTH_RATE[COLOR_GROWTH_RATE.length - 1].r,
               COLOR_GROWTH_RATE[COLOR_GROWTH_RATE.length - 1].g,
               COLOR_GROWTH_RATE[COLOR_GROWTH_RATE.length - 1].b,
               nAlpha
            );
      }
   }

   public static final void updateMAX_Army() {
      MAX_PROVINCE_VALUE = 0;
      if (FOG_OF_WAR == 0) {
         for (int i = 0; i < core.getProvinSize(); i++) {
            if (core.getProv(i).getWastelandLvl() < 0 && core.getProvinceArmy(i) > MAX_PROVINCE_VALUE) {
               MAX_PROVINCE_VALUE = core.getProvinceArmy(i);
            }
         }
      } else {
         for (int i = 0; i < core.getProvinSize(); i++) {
            if (core.getProv(i).getWastelandLvl() < 0 && core.getPlayer(PLAYER_TURN_ID).getFog(i) && core.getProvinceArmy(i) > MAX_PROVINCE_VALUE) {
               MAX_PROVINCE_VALUE = core.getProvinceArmy(i);
            }
         }
      }
   }

   public static final Color getProvinceArmyColor_Neutral(int nData) {
      return new Color(COLOR_PROVINCE_ARMY_MAX.r, COLOR_PROVINCE_ARMY_MAX.g, COLOR_PROVINCE_ARMY_MAX.b, 0.2875F + 0.2875F * ((float)nData / MAX_PROVINCE_VALUE));
   }

   public static final Color getProvinceArmyColor_Own(int nData) {
      return new Color(
         diplomacyColors_GameData.COLOR_DIPLOMACY_OWN_PROVINCES.getR(),
         diplomacyColors_GameData.COLOR_DIPLOMACY_OWN_PROVINCES.getG(),
         diplomacyColors_GameData.COLOR_DIPLOMACY_OWN_PROVINCES.getB(),
         0.2875F + 0.2875F * ((float)nData / MAX_PROVINCE_VALUE)
      );
   }

   public static final Color getProvinceArmyColor_AtWar(int nData) {
      return new Color(
         diplomacyColors_GameData.COLOR_DIPLOMACY_AT_WAR.getR(),
         diplomacyColors_GameData.COLOR_DIPLOMACY_AT_WAR.getG(),
         diplomacyColors_GameData.COLOR_DIPLOMACY_AT_WAR.getB(),
         0.2875F + 0.2875F * ((float)nData / MAX_PROVINCE_VALUE)
      );
   }

   public static final Color getProvinceArmyColor_Alliance(int nData) {
      return new Color(
         diplomacyColors_GameData.COLOR_DIPLOMACY_ALLIANCE.getR(),
         diplomacyColors_GameData.COLOR_DIPLOMACY_ALLIANCE.getG(),
         diplomacyColors_GameData.COLOR_DIPLOMACY_ALLIANCE.getB(),
         0.2875F + 0.2875F * ((float)nData / MAX_PROVINCE_VALUE)
      );
   }

   public static final void updateMAX_PROVINCE_VALUE() {
      MAX_PROVINCE_VALUE = 1;

      for (int i = 0; i < core.getProvinSize(); i++) {
         if (!core.getProv(i).getSeaProv() && core.getProv(i).getWastelandLvl() < 0 && core.getProvinceValue(i) > MAX_PROVINCE_VALUE) {
            MAX_PROVINCE_VALUE = core.getProvinceValue(i);
         }
      }
   }

   public static final Color getProvinceValueColor(int nData) {
      return getColorStep(
         new Color(1.0F, 1.0F, 0.8039216F, 0.75F),
         new Color(0.9098039F, 0.09411765F, 0.09411765F, 0.75F),
         nData,
         MAX_PROVINCE_VALUE,
         0.67499995F + 0.075F * ((float)nData / MAX_PROVINCE_VALUE)
      );
   }

   public static void drLOA(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, int nHeight, float nProgress) {
      drLOA(oSB, nPosX, nPosY, nWidth, nHeight, nProgress, "");
   }

   public static final Color getEconomyColor(int nData, float nAlpha) {
      switch (nData / 10) {
         case 0:
            return getColorStep(COLOR_ECONOMY_GRADIENT[0], COLOR_ECONOMY_GRADIENT[1], nData % 10, 10, nAlpha);
         case 1:
            return getColorStep(COLOR_ECONOMY_GRADIENT[1], COLOR_ECONOMY_GRADIENT[2], nData % 10, 10, nAlpha);
         case 2:
            return getColorStep(COLOR_ECONOMY_GRADIENT[2], COLOR_ECONOMY_GRADIENT[3], nData % 10, 10, nAlpha);
         case 3:
            return getColorStep(COLOR_ECONOMY_GRADIENT[3], COLOR_ECONOMY_GRADIENT[4], nData % 10, 10, nAlpha);
         case 4:
            return getColorStep(COLOR_ECONOMY_GRADIENT[4], COLOR_ECONOMY_GRADIENT[5], nData % 10, 10, nAlpha);
         case 5:
            return getColorStep(COLOR_ECONOMY_GRADIENT[5], COLOR_ECONOMY_GRADIENT[6], nData % 10, 10, nAlpha);
         case 6:
            return getColorStep(COLOR_ECONOMY_GRADIENT[6], COLOR_ECONOMY_GRADIENT[7], nData % 10, 10, nAlpha);
         case 7:
            return getColorStep(COLOR_ECONOMY_GRADIENT[7], COLOR_ECONOMY_GRADIENT[8], nData % 10, 10, nAlpha);
         case 8:
            return getColorStep(COLOR_ECONOMY_GRADIENT[8], COLOR_ECONOMY_GRADIENT[9], nData % 10, 10, nAlpha);
         case 9:
            return getColorStep(COLOR_ECONOMY_GRADIENT[9], COLOR_ECONOMY_GRADIENT[10], nData % 10, 10, nAlpha);
         case 10:
            return new Color(COLOR_ECONOMY_GRADIENT[10].r, COLOR_ECONOMY_GRADIENT[10].g, COLOR_ECONOMY_GRADIENT[10].b, nAlpha);
         default:
            return new Color(COLOR_ECONOMY_GRADIENT[10].r, COLOR_ECONOMY_GRADIENT[10].g, COLOR_ECONOMY_GRADIENT[10].b, nAlpha);
      }
   }

   public static final Color getTechnologyLevelColor(int nData, float nAlpha) {
      switch (nData / 10) {
         case 0:
            return getColorStep(COLOR_TECHNOLOGY_LEVEL[0], COLOR_TECHNOLOGY_LEVEL[1], nData % 10, 10, nAlpha);
         case 1:
            return getColorStep(COLOR_TECHNOLOGY_LEVEL[1], COLOR_TECHNOLOGY_LEVEL[2], nData % 10, 10, nAlpha);
         case 2:
            return getColorStep(COLOR_TECHNOLOGY_LEVEL[2], COLOR_TECHNOLOGY_LEVEL[3], nData % 10, 10, nAlpha);
         case 3:
            return getColorStep(COLOR_TECHNOLOGY_LEVEL[3], COLOR_TECHNOLOGY_LEVEL[4], nData % 10, 10, nAlpha);
         case 4:
            return getColorStep(COLOR_TECHNOLOGY_LEVEL[4], COLOR_TECHNOLOGY_LEVEL[5], nData % 10, 10, nAlpha);
         case 5:
            return getColorStep(COLOR_TECHNOLOGY_LEVEL[5], COLOR_TECHNOLOGY_LEVEL[6], nData % 10, 10, nAlpha);
         case 6:
            return getColorStep(COLOR_TECHNOLOGY_LEVEL[6], COLOR_TECHNOLOGY_LEVEL[7], nData % 10, 10, nAlpha);
         case 7:
            return getColorStep(COLOR_TECHNOLOGY_LEVEL[7], COLOR_TECHNOLOGY_LEVEL[8], nData % 10, 10, nAlpha);
         case 8:
            return getColorStep(COLOR_TECHNOLOGY_LEVEL[8], COLOR_TECHNOLOGY_LEVEL[9], nData % 10, 10, nAlpha);
         case 9:
            return getColorStep(COLOR_TECHNOLOGY_LEVEL[9], COLOR_TECHNOLOGY_LEVEL[10], nData % 10, 10, nAlpha);
         case 10:
            return new Color(COLOR_TECHNOLOGY_LEVEL[10].r, COLOR_TECHNOLOGY_LEVEL[10].g, COLOR_TECHNOLOGY_LEVEL[10].b, nAlpha);
         default:
            return new Color(COLOR_TECHNOLOGY_LEVEL[10].r, COLOR_TECHNOLOGY_LEVEL[10].g, COLOR_TECHNOLOGY_LEVEL[10].b, nAlpha);
      }
   }

   public static final void initEditdiplomacyColors_GameData() {
      diplomacyColors_GameData = new DiplomacyColors_GameData2();
      diplomacyColors_GameData.COLOR_DIPLOMACY_OWN_PROVINCES = new Color_GameData(0.2F, 0.6F, 1.0F);
      diplomacyColors_GameData.COLOR_DIPLOMACY_AT_WAR = new Color_GameData(0.8F, 0.0F, 0.0F);
      diplomacyColors_GameData.COLOR_DIPLOMACY_ALLIANCE = new Color_GameData(0.0F, 0.4F, 1.0F);
      diplomacyColors_GameData.COLOR_DIPLOMACY_PACT = new Color_GameData(1.0F, 1.0F, 0.6F);
      diplomacyColors_GameData.COLOR_DIPLOMACY_PACT_MAX = new Color_GameData(0.8F, 0.8F, 0.0F);
      diplomacyColors_GameData.COLOR_DIPLOMACY_VASSAL = new Color_GameData(0.28235295F, 0.47843137F, 0.8627451F);
      diplomacyColors_GameData.COLOR_DIPLOMACY_INDEPENDENCE = new Color_GameData(0.7254902F, 0.28235295F, 0.8627451F);
      diplomacyColors_GameData.COLOR_DIPLOMACY_NEUTRAL = new Color_GameData(0.9411765F, 0.9411765F, 0.9411765F);
      diplomacyColors_GameData.COLOR_DIPLOMACY_MILITARY_ACCESS = new Color_GameData(0.9411765F, 0.9411765F, 0.9411765F);
      diplomacyColors_GameData.COLOR_DIPLOMACY_DEFENSIVE_PACT = new Color_GameData(0.9411765F, 0.9411765F, 0.9411765F);
      Color_GameData[] tempCOLOR_DIPLOMACY_NEGATIVE = new Color_GameData[]{
         new Color_GameData(0.92941177F, 0.627451F, 0.5882353F),
         new Color_GameData(0.89411765F, 0.5568628F, 0.45490196F),
         new Color_GameData(0.85490197F, 0.48235294F, 0.32156864F),
         new Color_GameData(0.8039216F, 0.40784314F, 0.20784314F),
         new Color_GameData(0.77254903F, 0.3647059F, 0.2F),
         new Color_GameData(0.73333335F, 0.3254902F, 0.2F),
         new Color_GameData(0.69411767F, 0.28627452F, 0.2F),
         new Color_GameData(0.654902F, 0.2509804F, 0.2F),
         new Color_GameData(0.62352943F, 0.22352941F, 0.2F),
         new Color_GameData(0.6F, 0.2F, 0.2F)
      };
      diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE = tempCOLOR_DIPLOMACY_NEGATIVE;
      Color_GameData[] tempCOLOR_DIPLOMACY_POSITIVE = new Color_GameData[]{
         new Color_GameData(0.6F, 0.8F, 0.6F),
         new Color_GameData(0.5176471F, 0.7607843F, 0.43137255F),
         new Color_GameData(0.40392157F, 0.70980394F, 0.2627451F),
         new Color_GameData(0.3019608F, 0.654902F, 0.12156863F),
         new Color_GameData(0.20392157F, 0.5921569F, 0.003921569F),
         new Color_GameData(0.14901961F, 0.5647059F, 0.0F),
         new Color_GameData(0.09411765F, 0.5137255F, 0.0F),
         new Color_GameData(0.05490196F, 0.46666667F, 0.0F),
         new Color_GameData(0.023529412F, 0.42745098F, 0.0F),
         new Color_GameData(0.0F, 0.4F, 0.0F)
      };
      diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE = tempCOLOR_DIPLOMACY_POSITIVE;
   }

   public static final void loadDiplomacyColors_GameData(String sTag) {
      try {
         FileHandle file = FileManager.loadFile("game/diplomacy_colors/packages/" + sTag);
         diplomacyColors_GameData = (DiplomacyColors_GameData2)deserialize(file.readBytes());
         return;
      } catch (ClassNotFoundException var2) {
      } catch (IOException var3) {
      }

      initEditdiplomacyColors_GameData();
   }

   public static final float getLOAPAD() {
      return isAndroid() && !LANDSCAPE ? 0.1F : 0.2F;
   }

   public static final Color getRelationColor(int nRelation, float nAlpha) {
      switch (nRelation / 10) {
         case -10:
            return new Color(
               diplomacyColors_GameData.COLOR_DIPLOMACY_AT_WAR.getR(),
               diplomacyColors_GameData.COLOR_DIPLOMACY_AT_WAR.getG(),
               diplomacyColors_GameData.COLOR_DIPLOMACY_AT_WAR.getB(),
               nAlpha
            );
         case -9:
            return getColorStep(
               new Color(
                  diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[8].getR(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[8].getG(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[8].getB(),
                  nAlpha
               ),
               new Color(
                  diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[9].getR(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[9].getG(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[9].getB(),
                  nAlpha
               ),
               -nRelation % 10,
               10,
               nAlpha
            );
         case -8:
            return getColorStep(
               new Color(
                  diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[7].getR(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[7].getG(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[7].getB(),
                  nAlpha
               ),
               new Color(
                  diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[8].getR(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[8].getG(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[8].getB(),
                  nAlpha
               ),
               -nRelation % 10,
               10,
               nAlpha
            );
         case -7:
            return getColorStep(
               new Color(
                  diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[6].getR(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[6].getG(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[6].getB(),
                  nAlpha
               ),
               new Color(
                  diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[7].getR(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[7].getG(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[7].getB(),
                  nAlpha
               ),
               -nRelation % 10,
               10,
               nAlpha
            );
         case -6:
            return getColorStep(
               new Color(
                  diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[5].getR(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[5].getG(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[5].getB(),
                  nAlpha
               ),
               new Color(
                  diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[6].getR(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[6].getG(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[6].getB(),
                  nAlpha
               ),
               -nRelation % 10,
               10,
               nAlpha
            );
         case -5:
            return getColorStep(
               new Color(
                  diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[4].getR(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[4].getG(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[4].getB(),
                  nAlpha
               ),
               new Color(
                  diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[5].getR(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[5].getG(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[5].getB(),
                  nAlpha
               ),
               -nRelation % 10,
               10,
               nAlpha
            );
         case -4:
            return getColorStep(
               new Color(
                  diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[3].getR(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[3].getG(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[3].getB(),
                  nAlpha
               ),
               new Color(
                  diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[4].getR(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[4].getG(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[4].getB(),
                  nAlpha
               ),
               -nRelation % 10,
               10,
               nAlpha
            );
         case -3:
            return getColorStep(
               new Color(
                  diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[2].getR(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[2].getG(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[2].getB(),
                  nAlpha
               ),
               new Color(
                  diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[3].getR(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[3].getG(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[3].getB(),
                  nAlpha
               ),
               -nRelation % 10,
               10,
               nAlpha
            );
         case -2:
            return getColorStep(
               new Color(
                  diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[1].getR(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[1].getG(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[1].getB(),
                  nAlpha
               ),
               new Color(
                  diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[2].getR(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[2].getG(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[2].getB(),
                  nAlpha
               ),
               -nRelation % 10,
               10,
               nAlpha
            );
         case -1:
            return getColorStep(
               new Color(
                  diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[0].getR(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[0].getG(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[0].getB(),
                  nAlpha
               ),
               new Color(
                  diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[1].getR(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[1].getG(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[1].getB(),
                  nAlpha
               ),
               -nRelation % 10,
               10,
               nAlpha
            );
         case 0:
            if (nRelation > 0) {
               return getColorStep(
                  new Color(
                     diplomacyColors_GameData.COLOR_DIPLOMACY_NEUTRAL.getR(),
                     diplomacyColors_GameData.COLOR_DIPLOMACY_NEUTRAL.getG(),
                     diplomacyColors_GameData.COLOR_DIPLOMACY_NEUTRAL.getB(),
                     nAlpha
                  ),
                  new Color(
                     diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[0].getR(),
                     diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[0].getG(),
                     diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[0].getB(),
                     nAlpha
                  ),
                  nRelation % 10,
                  10,
                  nAlpha
               );
            }

            return getColorStep(
               new Color(
                  diplomacyColors_GameData.COLOR_DIPLOMACY_NEUTRAL.getR(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_NEUTRAL.getG(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_NEUTRAL.getB(),
                  nAlpha
               ),
               new Color(
                  diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[0].getR(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[0].getG(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[0].getB(),
                  nAlpha
               ),
               -nRelation % 10,
               10,
               nAlpha
            );
         case 1:
            return getColorStep(
               new Color(
                  diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[0].getR(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[0].getG(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[0].getB(),
                  nAlpha
               ),
               new Color(
                  diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[1].getR(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[1].getG(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[1].getB(),
                  nAlpha
               ),
               nRelation % 10,
               10,
               nAlpha
            );
         case 2:
            return getColorStep(
               new Color(
                  diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[1].getR(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[1].getG(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[1].getB(),
                  nAlpha
               ),
               new Color(
                  diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[2].getR(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[2].getG(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[2].getB(),
                  nAlpha
               ),
               nRelation % 10,
               10,
               nAlpha
            );
         case 3:
            return getColorStep(
               new Color(
                  diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[2].getR(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[2].getG(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[2].getB(),
                  nAlpha
               ),
               new Color(
                  diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[3].getR(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[3].getG(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[3].getB(),
                  nAlpha
               ),
               nRelation % 10,
               10,
               nAlpha
            );
         case 4:
            return getColorStep(
               new Color(
                  diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[3].getR(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[3].getG(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[3].getB(),
                  nAlpha
               ),
               new Color(
                  diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[4].getR(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[4].getG(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[4].getB(),
                  nAlpha
               ),
               nRelation % 10,
               10,
               nAlpha
            );
         case 5:
            return getColorStep(
               new Color(
                  diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[4].getR(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[4].getG(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[4].getB(),
                  nAlpha
               ),
               new Color(
                  diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[5].getR(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[5].getG(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[5].getB(),
                  nAlpha
               ),
               nRelation % 10,
               10,
               nAlpha
            );
         case 6:
            return getColorStep(
               new Color(
                  diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[5].getR(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[5].getG(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[5].getB(),
                  nAlpha
               ),
               new Color(
                  diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[6].getR(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[6].getG(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[6].getB(),
                  nAlpha
               ),
               nRelation % 10,
               10,
               nAlpha
            );
         case 7:
            return getColorStep(
               new Color(
                  diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[6].getR(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[6].getG(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[6].getB(),
                  nAlpha
               ),
               new Color(
                  diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[7].getR(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[7].getG(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[7].getB(),
                  nAlpha
               ),
               nRelation % 10,
               10,
               nAlpha
            );
         case 8:
            return getColorStep(
               new Color(
                  diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[7].getR(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[7].getG(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[7].getB(),
                  nAlpha
               ),
               new Color(
                  diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[8].getR(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[8].getG(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[8].getB(),
                  nAlpha
               ),
               nRelation % 10,
               10,
               nAlpha
            );
         case 9:
            return getColorStep(
               new Color(
                  diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[8].getR(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[8].getG(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[8].getB(),
                  nAlpha
               ),
               new Color(
                  diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[9].getR(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[9].getG(),
                  diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[9].getB(),
                  nAlpha
               ),
               nRelation % 10,
               10,
               nAlpha
            );
         case 10:
            return new Color(
               diplomacyColors_GameData.COLOR_DIPLOMACY_ALLIANCE.getR(),
               diplomacyColors_GameData.COLOR_DIPLOMACY_ALLIANCE.getG(),
               diplomacyColors_GameData.COLOR_DIPLOMACY_ALLIANCE.getB(),
               nAlpha
            );
         default:
            return new Color(0.0F, 0.0F, 0.0F, ALPHA_DIPLOMACY);
      }
   }

   public static final Color getPactColor(int nNumOfTurns, float nAlpha) {
      return getColorStep(
         new Color(
            diplomacyColors_GameData.COLOR_DIPLOMACY_PACT.getR(),
            diplomacyColors_GameData.COLOR_DIPLOMACY_PACT.getG(),
            diplomacyColors_GameData.COLOR_DIPLOMACY_PACT.getB(),
            nAlpha
         ),
         new Color(
            diplomacyColors_GameData.COLOR_DIPLOMACY_PACT_MAX.getR(),
            diplomacyColors_GameData.COLOR_DIPLOMACY_PACT_MAX.getG(),
            diplomacyColors_GameData.COLOR_DIPLOMACY_PACT_MAX.getB(),
            nAlpha
         ),
         nNumOfTurns,
         GameValues.gvDipNonAggression.DIPLOMACY_MAX_NUMBER_OF_TURNS_NON_AGGRESSION_PACT,
         nAlpha
      );
   }

   public static final Color getTruceColor(float nAlpha) {
      return new Color(1.0F, 1.0F, 1.0F, nAlpha);
   }

   public static void updateColorDashed() {
      try {
         if (map.getMpS().getCurrSc() > 1.0F) {
            if (map.getMpS().getCurrSc() < 4.0F) {
               COLOR_PROVINCE_DASHED = new Color(
                  COLOR_PROVINCE_DASHED.r, COLOR_PROVINCE_DASHED.g, COLOR_PROVINCE_DASHED.b, 0.65F - 0.1F * (map.getMpS().getCurrSc() / 4.0F)
               );
            } else {
               COLOR_PROVINCE_DASHED = new Color(COLOR_PROVINCE_DASHED.r, COLOR_PROVINCE_DASHED.g, COLOR_PROVINCE_DASHED.b, 0.54999995F);
            }
         } else {
            COLOR_PROVINCE_DASHED = new Color(COLOR_PROVINCE_DASHED.r, COLOR_PROVINCE_DASHED.g, COLOR_PROVINCE_DASHED.b, 0.65F);
         }
      } catch (Exception ex) {
         COLOR_PROVINCE_DASHED = new Color(COLOR_PROVINCE_DASHED.r, COLOR_PROVINCE_DASHED.g, COLOR_PROVINCE_DASHED.b, 0.65F);
      }
   }

   public static final String extraRandomTag() {
      String output = "";

      for (int i = 0; i < 8; i++) {
         output = output + (char)(97 + oR.nextInt(26));
      }

      return output;
   }

   public static final String extraRandomTagShort() {
      String output = "";

      for (int i = 0; i < 4; i++) {
         output = output + (char)(97 + oR.nextInt(26));
      }

      return output;
   }

   public static final String extraRandm_UPDATE_KEY() {
      String output = "";

      for (int i = 0; i < 14; i++) {
         output = output + (char)(97 + oR.nextInt(26));
      }

      return output;
   }

   public static final void buildCreateScenario_TechnologyLevelsByContinents() {
      initCreateScenario_TechnologyLevelsByContinents_Civ();

      for (int i = 1; i < core.getCivsSize(); i++) {
         lCreateScenario_TechnologyBContinents.add(new ArrayList<>());
      }
   }

   public static final void addCreateScenario_TechnologyLevelsByContinents_Civ() {
      lCreateScenario_TechnologyBContinents.add(new ArrayList<>());
   }

   public static final void initCreateScenario_TechnologyLevelsByContinents_Civ() {
      if (lCreateScenario_TechnologyBContinents != null) {
         lCreateScenario_TechnologyBContinents.clear();
         lCreateScenario_TechnologyBContinents = null;
      }

      lCreateScenario_TechnologyBContinents = new ArrayList<>();
   }

   public static final void addCreateScenario_TechnologyLevelsByContinents_Civ(List<Scenario_GameData_Technology> nData) {
      if (nData == null) {
         lCreateScenario_TechnologyBContinents.add(new ArrayList<>());
      } else {
         lCreateScenario_TechnologyBContinents.add(nData);
      }
   }

   public static final void removeCreateScenario_TechnologyLevelsByContinents_Civ(int i) {
      lCreateScenario_TechnologyBContinents.remove(i);
   }

   public static final void setCreateScenario_TechnologyLevelsByContinents_Continent(int nCivID, int nContinentID, int nPercentage) {
      for (int i = 0; i < lCreateScenario_TechnologyBContinents.get(nCivID).size(); i++) {
         if (nContinentID == lCreateScenario_TechnologyBContinents.get(nCivID).get(i).getContinentID()) {
            lCreateScenario_TechnologyBContinents.get(nCivID).get(i).setPercentage(nPercentage);
            return;
         }
      }

      lCreateScenario_TechnologyBContinents.get(nCivID).add(new Scenario_GameData_Technology(nContinentID, nPercentage));
   }

   public static final int getCreateScenario_TechnologyLevelsByContinents_Continent(int nCivID, int nContinentID) {
      try {
         for (int i = 0; i < lCreateScenario_TechnologyBContinents.get(nCivID).size(); i++) {
            if (nContinentID == lCreateScenario_TechnologyBContinents.get(nCivID).get(i).getContinentID()) {
               return lCreateScenario_TechnologyBContinents.get(nCivID).get(i).getPercentage();
            }
         }

         return 100;
      } catch (Exception ex) {
         if (lCreateScenario_TechnologyBContinents == null) {
            lCreateScenario_TechnologyBContinents = new ArrayList<>();
         }

         lCreateScenario_TechnologyBContinents.add(new ArrayList<>());
         exceptionStack(ex);
         return 100;
      }
   }

   public static final void addUndoAssignProvinces(int iProvinceID, int iCivID) {
      if (lCreateScenario_UndoAssignProvsCivID.size() > 499) {
         lCreateScenario_UndoAssignProvsCivID.remove(0);
      }

      lCreateScenario_UndoAssignProvsCivID.add(new Undo_AssignProvinceCiv(iProvinceID, iCivID));
      menus.setCreate_Scenario_AssignUndoButton(true);
   }

   public static final void addUndoAssignProvincesInGame(int iProvinceID, int iCivID) {
      if (lCreateScenario_UndoAssignProvsCivID.size() > 499) {
         lCreateScenario_UndoAssignProvsCivID.remove(0);
      }

      lCreateScenario_UndoAssignProvsCivID.add(new Undo_AssignProvinceCiv(iProvinceID, iCivID));
      menus.setInGame_AssignUndoButton(true);
   }

   public static void removeUndoAssignProvinces() {
      if (lCreateScenario_UndoAssignProvsCivID.size() > 0) {
         lCreateScenario_UndoAssignProvsCivID.remove(lCreateScenario_UndoAssignProvsCivID.size() - 1);
      }

      if (lCreateScenario_UndoAssignProvsCivID.size() == 0) {
         menus.setCreate_Scenario_AssignUndoButton(false);
      }
   }

   public static final boolean canFormACiv(int nCivID, String nCivTag, boolean bDisposeData) {
      if (!doesNotExists_FormableCiv(nCivTag)) {
         return false;
      }

      if (!core.isAtPeace(nCivID)) {
         return false;
      }

      if (core.getCiv(nCivID).getGold() < GameValues.gvFormCiv.COST_OF_FORM_CIVILIZATION_GOLD) {
         return false;
      }

      if (core.getCiv(nCivID).getDiploPoints() < GameValues.gvFormCiv.COST_OF_FORM_CIVILIZATION_DIPLOMACY_POINTS) {
         return false;
      }

      if (core.getCiv(nCivID).getCivId() != core.getCiv(nCivID).getPuppetOfCiv()) {
         return false;
      }

      if (bDisposeData) {
         loadFormableCiv_GameData(nCivTag);
      }

      if (!ownAllProvinces_FormableCiv(nCivID)) {
         if (bDisposeData) {
            formableCivs_GameData = null;
         }

         return false;
      } else {
         if (bDisposeData) {
            formableCivs_GameData = null;
         }

         return true;
      }
   }

   public static final boolean formCiv(int nCivID) {
      if (!canFormACiv(nCivID, formableCivs_GameData.getFormableCivTag(), false)) {
         return false;
      }

      core.getCiv(nCivID).clearTagsCanForm();
      core.getCiv(nCivID).setCivTag(formableCivs_GameData.getFormableCivTag());
      core.getCiv(nCivID).setCivName(lang.getCiv(core.getCiv(nCivID).getCivTag()));
      Core.addSimpleTask(new Core.SimpleTask("formCivLoadFlag" + nCivID, nCivID) {
         @Override
         public void update() {
            try {
               CFG.core.getCiv(this.id).loadFlag();
            } catch (Exception ex) {
               CFG.exceptionStack(ex);
            }
         }
      });

      for (int i = 0; i < core.getCiv(nCivID).getCivRegionsSize(); i++) {
         core.getCiv(nCivID).getCivRegion(i).buildScaleOfText();
      }

      if (core.getProv(formableCivs_GameData.getCapitalProvinceID()).getWastelandLvl() < 0
         && !core.getProv(formableCivs_GameData.getCapitalProvinceID()).getSeaProv()
         && formableCivs_GameData.getCapitalProvinceID() != core.getCiv(nCivID).getCapitalProvID()) {
         if (core.getCiv(nCivID).getCapitalProvID() >= 0) {
            for (int k = 0; k < core.getProv(core.getCiv(nCivID).getCapitalProvID()).getCitiesSize(); k++) {
               if (core.getProv(core.getCiv(nCivID).getCapitalProvID()).getCit(k).getCityLevel() == getEditorCityLevel(0)) {
                  core.getProv(core.getCiv(nCivID).getCapitalProvID()).getCit(k).setCityLevel(getEditorCityLevel(1));
               }
            }

            core.getProv(core.getCiv(nCivID).getCapitalProvID()).setIsCapital(false);
         }

         core.getCiv(nCivID).setCapitalProvID(formableCivs_GameData.getCapitalProvinceID());
         core.getProv(formableCivs_GameData.getCapitalProvinceID()).setIsCapital(true);
         if (core.getCiv(nCivID).getCapitalProvID() >= 0) {
            core.getCiv(nCivID).setCoreCapitalProvID(core.getCiv(nCivID).getCapitalProvID());
            if (core.getProv(core.getCiv(nCivID).getCapitalProvID()).getCitiesSize() > 0) {
               core.getProv(core.getCiv(nCivID).getCapitalProvID()).getCit(0).setCityLevel(getEditorCityLevel(0));
            }
         }
      }

      core.getCiv(nCivID).updateCivilizationIdeology();
      core.getCiv(nCivID).setGold(core.getCiv(nCivID).getGold() - GameValues.gvFormCiv.COST_OF_FORM_CIVILIZATION_GOLD);
      core.getCiv(nCivID).setDiploPoints(core.getCiv(nCivID).getDiploPoints() - GameValues.gvFormCiv.COST_OF_FORM_CIVILIZATION_DIPLOMACY_POINTS);

      try {
         try {
            try {
               FileHandle fileCiv = FileManager.loadFile("game/civilizations/" + formableCivs_GameData.getFormableCivTag());
               Civilization_GameData3 tempCivData = (Civilization_GameData3)deserialize(fileCiv.readBytes());
               core.getCiv(nCivID).setR(tempCivData.getR());
               core.getCiv(nCivID).setG(tempCivData.getG());
               core.getCiv(nCivID).setB(tempCivData.getB());
            } catch (GdxRuntimeException e) {
               FileHandle fileCiv = FileManager.loadFile("game/civilizations/" + ideologiesMgr.getRealTag(formableCivs_GameData.getFormableCivTag()));
               Civilization_GameData3 tempCivData = (Civilization_GameData3)deserialize(fileCiv.readBytes());
               int tempIdeologyID = ideologiesMgr.getIdeologyID(formableCivs_GameData.getFormableCivTag());
               Color tempColor = getColorMixed(
                  new Color(tempCivData.getR() / 255.0F, tempCivData.getG() / 255.0F, tempCivData.getB() / 255.0F, 0.775F),
                  new Color(
                     ideologiesMgr.getIdeologyID(tempIdeologyID).getColor().r,
                     ideologiesMgr.getIdeologyID(tempIdeologyID).getColor().g,
                     ideologiesMgr.getIdeologyID(tempIdeologyID).getColor().b,
                     0.225F
                  )
               );
               core.getCiv(nCivID).setR((int)(tempColor.r * 255.0F));
               core.getCiv(nCivID).setG((int)(tempColor.g * 255.0F));
               core.getCiv(nCivID).setB((int)(tempColor.b * 255.0F));
            }
         } catch (GdxRuntimeException ex) {
            try {
               FileHandle fileCiv = Gdx.files.local("game/civilizations/" + formableCivs_GameData.getFormableCivTag());
               Civilization_GameData3 tempCivData = (Civilization_GameData3)deserialize(fileCiv.readBytes());
               core.getCiv(nCivID).setR(tempCivData.getR());
               core.getCiv(nCivID).setG(tempCivData.getG());
               core.getCiv(nCivID).setB(tempCivData.getB());
            } catch (GdxRuntimeException e) {
               try {
                  FileHandle fileCiv = Gdx.files.local("game/civilizations/" + ideologiesMgr.getRealTag(formableCivs_GameData.getFormableCivTag()));
                  Civilization_GameData3 tempCivData = (Civilization_GameData3)deserialize(fileCiv.readBytes());
                  int tempIdeologyID = ideologiesMgr.getIdeologyID(formableCivs_GameData.getFormableCivTag());
                  Color tempColor = getColorMixed(
                     new Color(tempCivData.getR() / 255.0F, tempCivData.getG() / 255.0F, tempCivData.getB() / 255.0F, 0.775F),
                     new Color(
                        ideologiesMgr.getIdeologyID(tempIdeologyID).getColor().r,
                        ideologiesMgr.getIdeologyID(tempIdeologyID).getColor().g,
                        ideologiesMgr.getIdeologyID(tempIdeologyID).getColor().b,
                        0.225F
                     )
                  );
                  core.getCiv(nCivID).setR((int)(tempColor.r * 255.0F));
                  core.getCiv(nCivID).setG((int)(tempColor.g * 255.0F));
                  core.getCiv(nCivID).setB((int)(tempColor.b * 255.0F));
               } catch (GdxRuntimeException eee) {
                  try {
                     if (isAndroid()) {
                        try {
                           FileHandle fileCiv = Gdx.files
                              .local(
                                 "game/civilizations_editor/"
                                    + ideologiesMgr.getRealTag(formableCivs_GameData.getFormableCivTag())
                                    + "/"
                                    + ideologiesMgr.getRealTag(formableCivs_GameData.getFormableCivTag())
                              );
                           Civilization_GameData3 tempCivData = (Civilization_GameData3)deserialize(fileCiv.readBytes());
                           core.getCiv(nCivID).setR(tempCivData.getR());
                           core.getCiv(nCivID).setG(tempCivData.getG());
                           core.getCiv(nCivID).setB(tempCivData.getB());
                        } catch (GdxRuntimeException erq) {
                           FileHandle fileCiv = FileManager.loadFile(
                              "game/civilizations_editor/"
                                 + ideologiesMgr.getRealTag(formableCivs_GameData.getFormableCivTag())
                                 + "/"
                                 + ideologiesMgr.getRealTag(formableCivs_GameData.getFormableCivTag())
                           );
                           Civilization_GameData3 tempCivData = (Civilization_GameData3)deserialize(fileCiv.readBytes());
                           core.getCiv(nCivID).setR(tempCivData.getR());
                           core.getCiv(nCivID).setG(tempCivData.getG());
                           core.getCiv(nCivID).setB(tempCivData.getB());
                        }
                     } else {
                        FileHandle fileCiv = FileManager.loadFile(
                           "game/civilizations_editor/"
                              + ideologiesMgr.getRealTag(formableCivs_GameData.getFormableCivTag())
                              + "/"
                              + ideologiesMgr.getRealTag(formableCivs_GameData.getFormableCivTag())
                        );
                        Civilization_GameData3 tempCivData = (Civilization_GameData3)deserialize(fileCiv.readBytes());
                        core.getCiv(nCivID).setR(tempCivData.getR());
                        core.getCiv(nCivID).setG(tempCivData.getG());
                        core.getCiv(nCivID).setB(tempCivData.getB());
                     }
                  } catch (GdxRuntimeException var8) {
                  }
               }
            }
         }
      } catch (ClassNotFoundException e) {
         if (LOGs) {
            exceptionStack(e);
         }
      } catch (IOException e) {
         if (LOGs) {
            exceptionStack(e);
         }
      }

      gameNewGame.updateFormableCivilizations(nCivID);

      for (int i = 0; i < core.getCiv(nCivID).getNumOfProvs(); i++) {
         core.getProv(core.getCiv(nCivID).getProvID(i)).setFromCivID(0);
      }

      return true;
   }

   public static final void addUndoWastelandProvince(int iProvinceID) {
      if (lCreateScenario_UndoWastelandProvinces.size() > 99) {
         lCreateScenario_UndoWastelandProvinces.remove(0);
      }

      lCreateScenario_UndoWastelandProvinces.add(iProvinceID);
      if (menus.getInCreateScenario_Available_Provinces()) {
         menus.setCreate_Scenario_AvailableProvinces_UndoButton(true);
      } else if (menus.getInMapEditor_WastelandMaps_Edit()) {
         menus.setMapEditor_WastelandMaps_Edit_UndoButton(true);
      }
   }

   public static void removeUndoWastelandProvince() {
      if (lCreateScenario_UndoWastelandProvinces.size() > 0) {
         lCreateScenario_UndoWastelandProvinces.remove(lCreateScenario_UndoWastelandProvinces.size() - 1);
      }

      if (lCreateScenario_UndoWastelandProvinces.size() == 0) {
         if (menus.getInCreateScenario_Available_Provinces()) {
            menus.setCreate_Scenario_AvailableProvinces_UndoButton(false);
         } else if (menus.getInMapEditor_WastelandMaps_Edit()) {
            menus.setMapEditor_WastelandMaps_Edit_UndoButton(false);
         }
      }
   }

   public static void loadFlagsCh() {
      Core.addSimpleTask(
         new Core.SimpleTask("loadFlagsCh") {
            @Override
            public void update() {
               if (CFG.flagOfCivilizationH.isEmpty()) {
                  for (int i = 0; i < ChallengesManager.challengeList.size(); i++) {
                     try {
                        try {
                           CFG.flagOfCivilizationH
                              .add(
                                 new Image(
                                    new Texture(FileManager.loadFile("game/flagsXH/" + ChallengesManager.challengeList.get(i).FORM_TAG + ".png")),
                                    TextureFilter.Linear
                                 )
                              );
                        } catch (GdxRuntimeException e) {
                           try {
                              try {
                                 CFG.flagOfCivilizationH
                                    .add(
                                       new Image(
                                          new Texture(
                                             FileManager.loadFile(
                                                "game/flagsXH/" + CFG.ideologiesMgr.getRealTag(ChallengesManager.challengeList.get(i).FORM_TAG) + ".png"
                                             )
                                          ),
                                          TextureFilter.Linear
                                       )
                                    );
                              } catch (Exception exr) {
                                 try {
                                    CFG.flagOfCivilizationH
                                       .add(
                                          new Image(
                                             new Texture(FileManager.loadFile("game/flagsH/" + ChallengesManager.challengeList.get(i).FORM_TAG + ".png")),
                                             TextureFilter.Linear
                                          )
                                       );
                                 } catch (Exception exrrr) {
                                    CFG.flagOfCivilizationH
                                       .add(
                                          new Image(
                                             new Texture(
                                                FileManager.loadFile(
                                                   "game/flagsH/" + CFG.ideologiesMgr.getRealTag(ChallengesManager.challengeList.get(i).FORM_TAG) + ".png"
                                                )
                                             ),
                                             TextureFilter.Linear
                                          )
                                       );
                                 }
                              }
                           } catch (GdxRuntimeException exr) {
                              if (CFG.isAndroid()) {
                                 try {
                                    CFG.flagOfCivilizationH
                                       .add(
                                          new Image(
                                             new Texture(
                                                Gdx.files
                                                   .local(
                                                      "game/civilizations_editor/"
                                                         + CFG.ideologiesMgr.getRealTag(ChallengesManager.challengeList.get(i).FORM_TAG)
                                                         + "/"
                                                         + CFG.ideologiesMgr.getRealTag(ChallengesManager.challengeList.get(i).FORM_TAG)
                                                         + "_FLH.png"
                                                   )
                                             ),
                                             TextureFilter.Linear
                                          )
                                       );
                                 } catch (GdxRuntimeException eq) {
                                    CFG.flagOfCivilizationH
                                       .add(
                                          new Image(
                                             new Texture(
                                                FileManager.loadFile(
                                                   "game/civilizations_editor/"
                                                      + CFG.ideologiesMgr.getRealTag(ChallengesManager.challengeList.get(i).FORM_TAG)
                                                      + "/"
                                                      + CFG.ideologiesMgr.getRealTag(ChallengesManager.challengeList.get(i).FORM_TAG)
                                                      + "_FLH.png"
                                                )
                                             ),
                                             TextureFilter.Linear
                                          )
                                       );
                                 }
                              } else {
                                 CFG.flagOfCivilizationH
                                    .add(
                                       new Image(
                                          new Texture(
                                             FileManager.loadFile(
                                                "game/civilizations_editor/"
                                                   + CFG.ideologiesMgr.getRealTag(ChallengesManager.challengeList.get(i).FORM_TAG)
                                                   + "/"
                                                   + CFG.ideologiesMgr.getRealTag(ChallengesManager.challengeList.get(i).FORM_TAG)
                                                   + "_FLH.png"
                                             )
                                          ),
                                          TextureFilter.Linear
                                       )
                                    );
                              }
                           }
                        }
                     } catch (Exception ex) {
                        CFG.flagOfCivilizationH.add(new Image(new Texture(FileManager.loadFile("game/flagsXH/ran.png")), TextureFilter.Linear));
                     }
                  }
               }
            }
         }
      );
   }

   public static final void updateNumOfAvailableProvinces() {
      iNumOfWastelandProvinces = 0;
      iNumOfAvailableProvinces = 0;

      for (int i = 0; i < core.getProvinSize(); i++) {
         if (!core.getProv(i).getSeaProv()) {
            if (core.getProv(i).getWastelandLvl() >= 0) {
               iNumOfWastelandProvinces++;
            } else {
               iNumOfAvailableProvinces++;
            }
         }
      }

      glyphLay.setText(fontMain.get(0), "" + iNumOfAvailableProvinces);
      iNumOfAvailableProvincesWidth = (int)glyphLay.width;
      glyphLay.setText(fontMain.get(0), "" + iNumOfWastelandProvinces);
      iNumOfWastelandProvincesWidth = (int)glyphLay.width;
   }

   public static final void resetManageDiplomacyIDs() {
      MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV1 = -1;
      MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV2 = -1;
      MANAGE_DIPLOMACY_CUSTOMIZE_ALLIANCE_ID = -1;
      MANAGE_DIPLOMACY_CUSTOMIZE_RELATIONS_CIV_ID = 1;
      MANAGE_DIPLOMACY_CUSTOMIZE_RELATIONS_CIV_ID2 = 0;
   }

   public static final void clearFonts() {
      for (int i = 0; i < fontMain.size(); i++) {
         fontMain.get(i).dispose();
         fontMain.set(i, null);
      }

      fontMain.clear();
   }

   public static final void loadFontMain() {
      clearFonts();
      Renderer.charset = lang.get("charset");
      loadFont(lang.get("font"), lang.get("charset"), settingsGD.FONT_MAIN_SIZEX);
      FONT_BOLD = fontMain.size() - 1;
      loadFont(lang.get("font"), lang.get("charset"), (int)Math.floor(settingsGD.FONT_MAIN_SIZEX * 0.9F));
      FONT_BOLD_SMALL = fontMain.size() - 1;
      loadFont(lang.get("font2"), lang.get("charset"), (int)Math.floor(settingsGD.FONT_MAIN_SIZEX * 0.9F));
      FONT_REGULAR_SMALL = fontMain.size() - 1;
      glyphLay.setText(fontMain.get(FONT_BOLD_SMALL), "AyӏdZOP38901ERLj");
      TEXT_HEIGHT_DEFAULT_SMALL = (int)glyphLay.height;
   }

   public static final void loadFont(String sFont, String charset, int fontSize) {
      FreeTypeFontGenerator generator = null;
      if (fontSize < 0) {
         fontSize = (int)(GameValues.DEFAULT_FONT_SIZE * GUI_SCALE);
      }

      try {
         generator = new FreeTypeFontGenerator(FileManager.loadFile("game/fonts/" + sFont));
      } catch (Exception ex) {
         generator = new FreeTypeFontGenerator(FileManager.loadFile("game/fonts/rbold.ttf"));
      }

      FreeTypeFontParameter params = new FreeTypeFontParameter();
      params.characters = charset;
      params.size = Math.max(fontSize, 6);
      params.color = Color.WHITE;
      params.minFilter = TextureFilter.Linear;
      params.magFilter = TextureFilter.Linear;
      fontMain.add(generator.generateFont(params));
      generator.dispose();
      if (fontMain.size() == 1) {
         glyphLay.setText(fontMain.get(0), "AyӏdZOP38901ERLj");
         TEXT_HEIGHT_DEFAULT = (int)glyphLay.height;
      }

      settingsGD.updateCitiesFontScale();
   }

   public static final void loadFontArmy() {
      if (fontArmy != null) {
         fontArmy.dispose();
         fontArmy = null;
      }

      String sFont = lang.get("fontArmy");
      if (sFont.equals("fontArmy")) {
         sFont = "rbold.ttf";
      }

      FreeTypeFontGenerator genaratorArmy = null;

      try {
         genaratorArmy = new FreeTypeFontGenerator(FileManager.loadFile("game/fonts/" + sFont));
      } catch (GdxRuntimeException ex) {
         genaratorArmy = new FreeTypeFontGenerator(FileManager.loadFile("game/fonts/rbold.ttf"));
      }

      FreeTypeFontParameter paramsArmy = new FreeTypeFontParameter();
      paramsArmy.size = Math.max(settingsGD.FONT_ARMY_SIZEX, 6);
      paramsArmy.color = Color.WHITE;
      paramsArmy.minFilter = TextureFilter.Linear;
      paramsArmy.magFilter = TextureFilter.Linear;
      paramsArmy.characters = "0123456789+-.,%?!ABCDEFGHIJKLMNOPQRSTUVWXYZ";
      fontArmy = genaratorArmy.generateFont(paramsArmy);
      genaratorArmy.dispose();
      glyphLay.setText(fontArmy, "-+1234567890");
      ARMY_HEIGHT = (int)glyphLay.height;
   }

   public static final void loadFontBorder() {
      if (fontBorder != null) {
         fontBorder.dispose();
         fontBorder = null;
      }

      String sFont = lang.get("fontCivNames");
      if (sFont.equals("font2")) {
         sFont = "rbold.ttf";
      }

      FreeTypeFontGenerator genarator = null;

      try {
         genarator = new FreeTypeFontGenerator(FileManager.loadFile("game/fonts/" + sFont));
      } catch (GdxRuntimeException ex) {
         genarator = new FreeTypeFontGenerator(FileManager.loadFile("game/fonts/rbold.ttf"));
      }

      FreeTypeFontParameter params = new FreeTypeFontParameter();
      params.characters = lang.get("charset");
      params.size = settingsGD.FONT_BORDER_SIZEX;
      params.color = new Color(
         settingsGD.civNamesFontColor.getR(), settingsGD.civNamesFontColor.getG(), settingsGD.civNamesFontColor.getB(), settingsGD.civNamesFontColor_ALPHA
      );
      params.minFilter = TextureFilter.Linear;
      params.magFilter = TextureFilter.Linear;
      params.borderColor = new Color(
         settingsGD.civNamesFontColorBorder.getR(),
         settingsGD.civNamesFontColorBorder.getG(),
         settingsGD.civNamesFontColorBorder.getB(),
         settingsGD.civNamesFontColorBorder_ALPHA
      );
      params.borderWidth = settingsGD.FONT_BORDER_WIDTH;
      fontBorder = genarator.generateFont(params);
      genarator.dispose();
      loadFontBorder2();
   }

   public static final void loadFontBorder2() {
      if (fontBorder2 != null) {
         fontBorder2.dispose();
         fontBorder2 = null;
      }

      String sFont = lang.get("fontCivNames");
      if (sFont.equals("font2")) {
         sFont = "rbold.ttf";
      }

      FreeTypeFontGenerator genarator = null;

      try {
         genarator = new FreeTypeFontGenerator(FileManager.loadFile("game/fonts/" + sFont));
      } catch (GdxRuntimeException ex) {
         genarator = new FreeTypeFontGenerator(FileManager.loadFile("game/fonts/rbold.ttf"));
      }

      FreeTypeFontParameter params = new FreeTypeFontParameter();
      params.characters = lang.get("charset");
      params.size = settingsGD.FONT_BORDER_SIZEX;
      params.color = new Color(
         settingsGD.civNamesFontColor.getR(), settingsGD.civNamesFontColor.getG(), settingsGD.civNamesFontColor.getB(), settingsGD.civNamesFontColor_ALPHA
      );
      params.minFilter = TextureFilter.Linear;
      params.magFilter = TextureFilter.Linear;
      params.borderColor = new Color(
         settingsGD.civNamesFontColorBorder.getR(),
         settingsGD.civNamesFontColorBorder.getG(),
         settingsGD.civNamesFontColorBorder.getB(),
         settingsGD.civNamesFontColorBorder_ALPHA
      );
      params.borderWidth = settingsGD.FONT_BORDER_WIDTH;
      fontBorder2 = genarator.generateFont(params);
      genarator.dispose();
   }

   public static final void drawTextDefault(SpriteBatch oSB, String sText, int nPosX, int nPosY, Color color) {
      try {
         fontMain.get(0).setColor(color);
         fontMain.get(0).draw(oSB, sText, nPosX, -nPosY);
      } catch (Exception var6) {
      }
   }

   public static final void drawTextBorder(SpriteBatch oSB, String sText, int nPosX, int nPosY, Color color) {
      try {
         fontBorder.setColor(color);
         fontBorder.draw(oSB, sText, nPosX, -nPosY);
      } catch (Exception ex) {
         if (LOGs) {
            exceptionStack(ex);
         }
      }
   }

   public static final void drawTextDefaultWithShadow(SpriteBatch oSB, String sText, int nPosX, int nPosY, Color color) {
      try {
         fontMain.get(0).setColor(new Color(0.0F, 0.0F, 0.0F, 0.7F));
         fontMain.get(0).draw(oSB, sText, nPosX - 1, -nPosY - 1);
         fontMain.get(0).setColor(color);
         fontMain.get(0).draw(oSB, sText, nPosX, -nPosY);
      } catch (Exception var6) {
      }
   }

   public static final void drawTextWithShadowRotated(SpriteBatch oSB, String sText, int nPosX, int nPosY, Color color, float rotate) {
      Matrix4 oldTransformMatrix = oSB.getTransformMatrix().cpy();

      try {
         Matrix4 mx4Font = new Matrix4();
         mx4Font.rotate(new Vector3(0.0F, 0.0F, 1.0F), rotate);
         mx4Font.trn(nPosX, -nPosY, 0.0F);
         oSB.setTransformMatrix(mx4Font);
         fontMain.get(0).setColor(new Color(0.0F, 0.0F, 0.0F, 0.7F));
         fontMain.get(0).draw(oSB, sText, -1.0F, -1.0F);
         fontMain.get(0).setColor(color);
         fontMain.get(0).draw(oSB, sText, 0.0F, 0.0F);
      } catch (Exception ex) {
         if (LOGs) {
            exceptionStack(ex);
         }
      } finally {
         oSB.setTransformMatrix(oldTransformMatrix);
      }
   }

   public static final void drawTextRotated(SpriteBatch oSB, String sText, int nPosX, int nPosY, Color color, float rotate) {
      Matrix4 oldTransformMatrix = oSB.getTransformMatrix().cpy();

      try {
         Matrix4 mx4Font = new Matrix4();
         mx4Font.rotate(new Vector3(0.0F, 0.0F, 1.0F), rotate);
         mx4Font.trn(nPosX, -nPosY, 0.0F);
         oSB.setTransformMatrix(mx4Font);
         fontMain.get(0).setColor(color);
         fontMain.get(0).draw(oSB, sText, 0.0F, 0.0F);
      } catch (Exception ex) {
         if (LOGs) {
            exceptionStack(ex);
         }
      } finally {
         oSB.setTransformMatrix(oldTransformMatrix);
      }
   }

   public static final void drawTextRotatedBorder(SpriteBatch oSB, String sText, int nPosX, int nPosY, Color color, float rotate) {
      Matrix4 oldTransformMatrix = oSB.getTransformMatrix().cpy();

      try {
         Matrix4 mx4Font = new Matrix4();
         mx4Font.rotate(new Vector3(0.0F, 0.0F, 1.0F), rotate);
         mx4Font.trn(nPosX, -nPosY, 0.0F);
         oSB.setTransformMatrix(mx4Font);
         fontBorder.setColor(color);
         fontBorder.draw(oSB, sText, 0.0F, 0.0F);
      } catch (Exception ex) {
         if (LOGs) {
            exceptionStack(ex);
         }
      } finally {
         oSB.setTransformMatrix(oldTransformMatrix);
      }
   }

   public static final void drawArmyText(SpriteBatch oSB, String sText, int nPosX, int nPosY, Color color) {
      try {
         fontArmy.setColor(color);
         fontArmy.draw(oSB, sText, nPosX, -nPosY);
      } catch (Exception var6) {
      }
   }

   public static final void drawArmyText_WithShadow(SpriteBatch oSB, String sText, int nPosX, int nPosY, Color color) {
      try {
         fontArmy.setColor(new Color(0.0F, 0.0F, 0.0F, 0.7F));
         fontArmy.draw(oSB, sText, nPosX - 1, -nPosY - 1);
         fontArmy.setColor(color);
         fontArmy.draw(oSB, sText, nPosX, -nPosY);
      } catch (Exception ex) {
         if (LOGs) {
            exceptionStack(ex);
         }
      }
   }

   public static final int getDarker(int iColor, int iMod) {
      return Math.round(Math.max(0, iColor - iMod));
   }

   public static final Color getDarker(Color nColor, int iMod, float nAlpha) {
      return new Color(
         Math.round(Math.max(0.0F, nColor.r * 255.0F - iMod) / 255.0F),
         Math.round(Math.max(0.0F, nColor.g * 255.0F - iMod) / 255.0F),
         Math.round(Math.max(0.0F, nColor.b * 255.0F - iMod) / 255.0F),
         nAlpha
      );
   }

   public static final float getColorStep(int iOld, int iNew, int iColorStepID, int numOfSteps) {
      return (iOld + (float)((iNew - iOld) * iColorStepID) / numOfSteps) / 255.0F;
   }

   public static final Color getColorStep(Color iOld, Color iNew, int iColorStepID, int numOfSteps, float fAlpha) {
      return new Color(
         iOld.r + (iNew.r - iOld.r) * iColorStepID / numOfSteps,
         iOld.g + (iNew.g - iOld.g) * iColorStepID / numOfSteps,
         iOld.b + (iNew.b - iOld.b) * iColorStepID / numOfSteps,
         fAlpha
      );
   }

   public static final Color getColorStep_WithAlpha(Color iOld, Color iNew, int iColorStepID, int numOfSteps) {
      return new Color(
         iOld.r + (iNew.r - iOld.r) * iColorStepID / numOfSteps,
         iOld.g + (iNew.g - iOld.g) * iColorStepID / numOfSteps,
         iOld.b + (iNew.b - iOld.b) * iColorStepID / numOfSteps,
         iOld.a + (iNew.a - iOld.a) * iColorStepID / numOfSteps
      );
   }

   public static final Color getColorMixed(Color iOld, Color iNew) {
      float tA = 1.0F - (1.0F - iOld.a) * (1.0F - iNew.a);
      return new Color(
         iNew.r * iNew.a / tA + iOld.r * iOld.a * (1.0F - iNew.a) / tA,
         iNew.g * iNew.a / tA + iOld.g * iOld.a * (1.0F - iNew.a) / tA,
         iNew.b * iNew.a / tA + iOld.b * iOld.a * (1.0F - iNew.a) / tA,
         iOld.a
      );
   }

   public static final float changeAnimationPos(int animationStepID, float animationChangeViewPos, boolean backAnimation, int nWidth) {
      switch (animationStepID) {
         case 0:
         case 1:
         case 12:
            animationChangeViewPos -= nWidth * 2.5F / 100.0F * (backAnimation ? -1 : 1);
            break;
         case 2:
         case 3:
         case 10:
         case 11:
            animationChangeViewPos -= nWidth * 5.0F / 100.0F * (backAnimation ? -1 : 1);
            break;
         case 4:
         case 5:
         case 8:
         case 9:
            animationChangeViewPos -= nWidth * 10.0F / 100.0F * (backAnimation ? -1 : 1);
            break;
         case 6:
         case 7:
            animationChangeViewPos -= nWidth * 15.0F / 100.0F * (backAnimation ? -1 : 1);
            break;
         case 13:
            animationChangeViewPos = -nWidth * (backAnimation ? -1 : 1);
      }

      return animationChangeViewPos;
   }

   public int getAppID() {
      sUM.sUI.storeStats();
      return 0;
   }

   public int getSecondsSinceComputerActive() {
      sUM.sUI.getStatI("computer_active", 0);
      return 0;
   }

   public int getServerRealTime() {
      sUM.sUI.requestCurrentStats();
      return (int)(System.currentTimeMillis() / 1000L);
   }

   public boolean isSteamRunning() {
      sUM.sUI.storeStats();
      return true;
   }

   public static final void showKeyboard() {
      showKeyboard(menus.getActiveMenuElemeID());
   }

   public static final void showKeyboard(int nMenuElemenID) {
      showKeyboard(menus.getActiveMenuID(), nMenuElemenID);
   }

   public static final void showKeyboard(int nActiveSliderMenuID, int nMenuElemenID) {
      try {
         if (Keyboard.colorPickerMode || Keyboard.commandsMode || Keyboard.mapModeSearch || Keyboard.rankSearch) {
            Keyboard.colorPickerMode = false;
            Keyboard.commandsMode = false;
            Keyboard.mapModeSearch = false;
            Keyboard.rankSearch = false;
         }

         updateKeyboard_Actions();
         if (Keyboard.numbers) {
            Keyboard.numbers = false;
            menus.getKeyboard().actionCloseMenu();
         }

         menus.setKeyboardActiveSliderMenuID(nActiveSliderMenuID);
         menus.setKeyboardActiveMenuElementID(nMenuElemenID);
         keybMess = menus.getActiveMenu().get(menus.getKeyboardActiveSliderMenuID()).getMenuElem(menus.getKeyboardActiveMenuElementID()).getTextE();
         menus.getKeyboard().setVisibleM(true);
      } catch (Exception ex) {
         exceptionStack(ex);
      }
   }

   public static final void showKeyboard_Rank() {
      if (!Keyboard.rankSearch) {
         Keyboard.commandsMode = false;
         Keyboard.colorPickerMode = false;
         Keyboard.rankSearch = true;
         Keyboard.mapModeSearch = false;
      }

      updateKeyboard_Actions();
      menus.setKeyboardActiveMenuElementID(menus.getActiveMenuElemeID());
      keybMess = "";
      menus.getKeyboard().setVisibleM(true);
   }

   public static final void showKeyboard_ColorPickerRGB(String nText) {
      if (!Keyboard.colorPickerMode) {
         Keyboard.colorPickerMode = true;
         Keyboard.commandsMode = false;
         Keyboard.mapModeSearch = false;
         Keyboard.rankSearch = false;
      }

      updateKeyboard_Actions();
      Keyboard.numbers = true;
      menus.getKeyboard().actionCloseMenu();
      keybMess = nText;
      menus.getKeyboard().setVisibleM(true);
   }

   public static final void showKeyboard_Commands() {
      if (!Keyboard.commandsMode) {
         Keyboard.commandsMode = true;
         Keyboard.colorPickerMode = false;
         Keyboard.mapModeSearch = false;
         Keyboard.rankSearch = false;
      }

      updateKeyboard_Actions();
      menus.setKeyboardActiveMenuElementID(menus.getActiveMenuElemeID());
      keybMess = "";
      menus.getKeyboard().setVisibleM(true);
   }

   public static final void showKeyboard_MapModes() {
      if (!Keyboard.mapModeSearch) {
         Keyboard.commandsMode = false;
         Keyboard.colorPickerMode = false;
         Keyboard.rankSearch = false;
         Keyboard.mapModeSearch = true;
      }

      updateKeyboard_Actions();
      menus.setKeyboardActiveMenuElementID(menus.getActiveMenuElemeID());
      keybMess = "";
      menus.getKeyboard().setVisibleM(true);
   }

   public static final void updateKeyboard_Actions() {
      if (Keyboard.colorPickerMode) {
         keyboardSave = new CFG.Keyboard_Action() {
            @Override
            public void action() {
               CFG.menus
                  .getColorPicker()
                  .RGBtoHSV(
                     Keyboard.activeColor_RGB_ID == 0 ? CFG.getKeyboardMessage_RGB() : (int)(CFG.menus.getColorPicker().getActiveColor().r * 255.0F),
                     Keyboard.activeColor_RGB_ID == 1 ? CFG.getKeyboardMessage_RGB() : (int)(CFG.menus.getColorPicker().getActiveColor().g * 255.0F),
                     Keyboard.activeColor_RGB_ID == 2 ? CFG.getKeyboardMessage_RGB() : (int)(CFG.menus.getColorPicker().getActiveColor().b * 255.0F)
                  );
               CFG.menus.getColorPicker().getColorPickerAction().update();
            }
         };
         keyboardDelete = new CFG.Keyboard_Action() {
            @Override
            public void action() {
               if (CFG.keybMess.length() > 3) {
                  CFG.keybMess = CFG.keybMess.substring(0, CFG.keybMess.length() - 1);
                  if (CFG.keybMess.length() == 3) {
                     CFG.keybMess = CFG.keybMess + 0;
                  }
               }

               CFG.keyboardSave.action();
            }
         };
         keyboardWrite = new CFG.Keyboard_Action_Write() {
            @Override
            public void action(String nChar) {
               try {
                  if (nChar.charAt(0) >= '0' && nChar.charAt(0) <= '9') {
                     if (CFG.keybMess.length() > 2 && CFG.keybMess.charAt(3) == '0') {
                        CFG.keybMess = CFG.keybMess.substring(0, 3) + nChar;
                     } else {
                        if (CFG.updateKeyboardCheck(nChar)) {
                           return;
                        }

                        CFG.keybMess = CFG.keybMess + nChar;
                     }

                     try {
                        if (CFG.keybMess.length() > 2 && Integer.parseInt(CFG.keybMess.substring(3, CFG.keybMess.length())) > 255) {
                           CFG.keybMess = CFG.keybMess.substring(0, 3) + "255";
                        }
                     } catch (Exception var3) {
                     }

                     CFG.keyboardSave.action();
                  }
               } catch (IndexOutOfBoundsException ex) {
                  CFG.keybMess = CFG.keybMess + nChar;
               }
            }
         };
      } else if (Keyboard.commandsMode) {
         keyboardSave = new CFG.Keyboard_Action() {
            @Override
            public void action() {
               Commands.execute(CFG.keybMess);
               CFG.keybMess = "";
            }
         };
         keyboardDelete = new CFG.Keyboard_Action() {
            @Override
            public void action() {
               if (CFG.keybMess.length() > 1) {
                  CFG.keybMess = CFG.keybMess.substring(0, CFG.keybMess.length() - 1);
               } else {
                  CFG.keybMess = "";
               }
            }
         };
         updateKeyboard_DefaultWrite();
      } else if (Keyboard.changeCivilizationNameMode > 0 && menus.getInGameView()) {
         keyboardSave = new CFG.Keyboard_Action() {
            @Override
            public void action() {
               if (CFG.keybMess.length() > 0) {
                  CFG.core.getCiv(Keyboard.changeCivilizationNameMode).setCivName(CFG.keybMess);
                  CFG.aCNC(Keyboard.changeCivilizationNameMode, CFG.keybMess);
                  CFG.core.setActiveProvID(CFG.core.getActiveProvID());

                  for (int i = 0; i < CFG.core.getCiv(Keyboard.changeCivilizationNameMode).getCivRegionsSize(); i++) {
                     CFG.core.getCiv(Keyboard.changeCivilizationNameMode).getCivRegion(i).buildScaleOfText();
                  }

                  if (CFG.menus.getInGameView()) {
                     CFG.updateActiveCivilizationInfoInGame();
                  } else if (CFG.menus.getInCreateNewGame()) {
                     CFG.updateActiveCivInfo_CreateNewGame();
                  }

                  Keyboard.changeCivilizationNameMode = -1;
               }
            }
         };
         keyboardDelete = new CFG.Keyboard_Action() {
            @Override
            public void action() {
               if (CFG.keybMess.length() > 1) {
                  CFG.keybMess = CFG.keybMess.substring(0, CFG.keybMess.length() - 1);
               } else {
                  CFG.keybMess = "";
               }
            }
         };
         updateKeyboard_DefaultWrite();
      } else if (Keyboard.mapModeSearch && menus.getInGameView()) {
         keyboardSave = new CFG.Keyboard_Action() {
            @Override
            public void action() {
               if (CFG.keybMess.length() > 0) {
                  try {
                     Menu_InGame_MapModes.searchText = CFG.keybMess;
                     CFG.menus.setVisible_InGame_MapModes_ResetTime(true);
                  } catch (Exception var2) {
                  }
               }
            }
         };
         keyboardDelete = new CFG.Keyboard_Action() {
            @Override
            public void action() {
               if (CFG.keybMess.length() > 1) {
                  CFG.keybMess = CFG.keybMess.substring(0, CFG.keybMess.length() - 1);
               } else {
                  CFG.keybMess = "";
               }

               Menu_InGame_MapModes.searchText = CFG.keybMess;
               CFG.menus.setVisible_InGame_MapModes_ResetTime(true);
            }
         };
         keyboardWrite = new CFG.Keyboard_Action_Write() {
            @Override
            public void action(String nChar) {
               if (!CFG.updateKeyboardCheck(nChar)) {
                  CFG.keybMess = CFG.keybMess + nChar;
                  Menu_InGame_MapModes.searchText = CFG.keybMess;
                  CFG.menus.setVisible_InGame_MapModes_ResetTime(true);
               }
            }
         };
      } else if (Keyboard.rankSearch && menus.getInGameView()) {
         keyboardSave = new CFG.Keyboard_Action() {
            @Override
            public void action() {
               if (CFG.keybMess.length() > 0) {
                  try {
                     Menu_InGameRank.searchText = CFG.keybMess;
                     CFG.menus.rebuildInGame_Rank();
                  } catch (Exception var2) {
                  }
               }
            }
         };
         keyboardDelete = new CFG.Keyboard_Action() {
            @Override
            public void action() {
               if (CFG.keybMess.length() > 1) {
                  CFG.keybMess = CFG.keybMess.substring(0, CFG.keybMess.length() - 1);
               } else {
                  CFG.keybMess = "";
               }

               Menu_InGameRank.searchText = CFG.keybMess;
               CFG.menus.rebuildInGame_Rank();
            }
         };
         keyboardWrite = new CFG.Keyboard_Action_Write() {
            @Override
            public void action(String nChar) {
               if (!CFG.updateKeyboardCheck(nChar)) {
                  CFG.keybMess = CFG.keybMess + nChar;
                  Menu_InGameRank.searchText = CFG.keybMess;
                  CFG.menus.rebuildInGame_Rank();
               }
            }
         };
      } else if (Keyboard.changeProvinceNameMode > 0 && menus.getInGameView()) {
         keyboardSave = new CFG.Keyboard_Action() {
            @Override
            public void action() {
               if (CFG.keybMess.length() > 0) {
                  CFG.core.getProv(Keyboard.changeProvinceNameMode).setName2(CFG.keybMess);
                  CFG.aPNC(Keyboard.changeProvinceNameMode, CFG.keybMess);
                  CFG.core.setActiveProvID(Keyboard.changeProvinceNameMode);

                  try {
                     if (Keyboard.changeCityNameIDToo >= 0) {
                        CFG.core.getProv(Keyboard.changeProvinceNameMode).getCit(Keyboard.changeCityNameIDToo).setCityName(CFG.keybMess);
                     }
                  } catch (Exception var2) {
                  }

                  Keyboard.changeProvinceNameMode = -1;
               }
            }
         };
         keyboardDelete = new CFG.Keyboard_Action() {
            @Override
            public void action() {
               if (CFG.keybMess.length() > 1) {
                  CFG.keybMess = CFG.keybMess.substring(0, CFG.keybMess.length() - 1);
               } else {
                  CFG.keybMess = "";
               }
            }
         };
         updateKeyboard_DefaultWrite();
      } else if (Keyboard.changeAllianceNameMode >= 0 && menus.getInGameView()) {
         keyboardSave = new CFG.Keyboard_Action() {
            @Override
            public void action() {
               if (CFG.keybMess.length() > 0) {
                  CFG.core.getAlliance(Keyboard.changeAllianceNameMode).setAllianceName(CFG.keybMess);
                  CFG.menus.rebuildInGame_Alliance(Keyboard.changeAllianceNameMode);
                  Keyboard.changeAllianceNameMode = -1;
               }
            }
         };
         keyboardDelete = new CFG.Keyboard_Action() {
            @Override
            public void action() {
               if (CFG.keybMess.length() > 1) {
                  CFG.keybMess = CFG.keybMess.substring(0, CFG.keybMess.length() - 1);
               } else {
                  CFG.keybMess = "";
               }
            }
         };
         updateKeyboard_DefaultWrite();
      } else if (menus.getInCreateScenario_Events() && !menus.getVisibleCreateScenario_Events_Edit()) {
         keyboardSave = new CFG.Keyboard_Action() {
            @Override
            public void action() {
               if (CFG.keybMess.length() > 0) {
                  Menu_CreateScenario_Events_List.searchText = CFG.keybMess;
                  if (!CFG.menus.getVisibleCreateScenario_Events_Edit()) {
                     CFG.menus.setVisibleCreateScenario_Events_List();
                  }
               } else {
                  Menu_CreateScenario_Events_List.searchText = "";
                  if (!CFG.menus.getVisibleCreateScenario_Events_Edit()) {
                     CFG.menus.setVisibleCreateScenario_Events_List();
                  }
               }
            }
         };
         keyboardDelete = new CFG.Keyboard_Action() {
            @Override
            public void action() {
               if (CFG.keybMess.length() > 1) {
                  CFG.keybMess = CFG.keybMess.substring(0, CFG.keybMess.length() - 1);
               } else {
                  CFG.keybMess = "";
               }

               if (CFG.keybMess.length() > 0) {
                  Menu_CreateScenario_Events_List.searchText = CFG.keybMess;
                  if (!CFG.menus.getVisibleCreateScenario_Events_Edit()) {
                     CFG.menus.setVisibleCreateScenario_Events_List();
                  }
               } else {
                  Menu_CreateScenario_Events_List.searchText = "";
                  if (!CFG.menus.getVisibleCreateScenario_Events_Edit()) {
                     CFG.menus.setVisibleCreateScenario_Events_List();
                  }
               }
            }
         };
         keyboardWrite = new CFG.Keyboard_Action_Write() {
            @Override
            public void action(String nChar) {
               if (!CFG.updateKeyboardCheck(nChar)) {
                  CFG.keybMess = CFG.keybMess + nChar;
                  if (CFG.keybMess.length() > 0) {
                     Menu_CreateScenario_Events_List.searchText = CFG.keybMess;
                     if (!CFG.menus.getVisibleCreateScenario_Events_Edit()) {
                        CFG.menus.setVisibleCreateScenario_Events_List();
                     }
                  } else {
                     Menu_CreateScenario_Events_List.searchText = "";
                     if (!CFG.menus.getVisibleCreateScenario_Events_Edit()) {
                        CFG.menus.setVisibleCreateScenario_Events_List();
                     }
                  }
               }
            }
         };
      } else if (menus.getInCreateScenario_Civilizations_Select()) {
         keyboardSave = new CFG.Keyboard_Action() {
            @Override
            public void action() {
               if (CFG.keybMess.length() > 0) {
                  CFG.sSearch = CFG.keybMess;
                  CFG.menus.rebuildCreateScenario_Civilizations_SelectList();
                  CFG.menus.getCreateScenario_Civilizations_SelectAlphabet();
               } else {
                  CFG.sSearch = null;
                  CFG.menus.rebuildCreateScenario_Civilizations_SelectList();
                  CFG.menus.getCreateScenario_Civilizations_SelectAlphabet();
               }
            }
         };
         keyboardDelete = new CFG.Keyboard_Action() {
            @Override
            public void action() {
               if (CFG.keybMess.length() > 1) {
                  CFG.keybMess = CFG.keybMess.substring(0, CFG.keybMess.length() - 1);
               } else {
                  CFG.keybMess = "";
               }

               if (CFG.keybMess.length() > 0) {
                  CFG.sSearch = CFG.keybMess;
                  CFG.menus.rebuildCreateScenario_Civilizations_SelectList();
                  CFG.menus.getCreateScenario_Civilizations_SelectAlphabet();
               } else {
                  CFG.sSearch = null;
                  CFG.menus.rebuildCreateScenario_Civilizations_SelectList();
                  CFG.menus.getCreateScenario_Civilizations_SelectAlphabet();
               }
            }
         };
         keyboardWrite = new CFG.Keyboard_Action_Write() {
            @Override
            public void action(String nChar) {
               if (!CFG.updateKeyboardCheck(nChar)) {
                  CFG.keybMess = CFG.keybMess + nChar;
                  if (CFG.keybMess.length() > 0) {
                     CFG.sSearch = CFG.keybMess;
                     CFG.menus.rebuildCreateScenario_Civilizations_SelectList();
                     CFG.menus.getCreateScenario_Civilizations_SelectAlphabet();
                  } else {
                     CFG.sSearch = null;
                     CFG.menus.rebuildCreateScenario_Civilizations_SelectList();
                     CFG.menus.getCreateScenario_Civilizations_SelectAlphabet();
                  }
               }
            }
         };
      } else if (menus.getInCreateScenario_Cores_AddCore()) {
         keyboardSave = new CFG.Keyboard_Action() {
            @Override
            public void action() {
               if (CFG.keybMess.length() > 0) {
                  CFG.sSearch = CFG.keybMess;
                  CFG.menus.rebuildCreateScenario_Cores_AddCore_List();
                  CFG.menus.getCreateScenario_Cores_AddCore_Alphabet();
               } else {
                  CFG.sSearch = null;
                  CFG.menus.rebuildCreateScenario_Cores_AddCore_List();
                  CFG.menus.getCreateScenario_Cores_AddCore_Alphabet();
               }
            }
         };
         keyboardDelete = new CFG.Keyboard_Action() {
            @Override
            public void action() {
               if (CFG.keybMess.length() > 1) {
                  CFG.keybMess = CFG.keybMess.substring(0, CFG.keybMess.length() - 1);
               } else {
                  CFG.keybMess = "";
               }

               if (CFG.keybMess.length() > 0) {
                  CFG.sSearch = CFG.keybMess;
                  CFG.menus.rebuildCreateScenario_Cores_AddCore_List();
                  CFG.menus.getCreateScenario_Cores_AddCore_Alphabet();
               } else {
                  CFG.sSearch = null;
                  CFG.menus.rebuildCreateScenario_Cores_AddCore_List();
                  CFG.menus.getCreateScenario_Cores_AddCore_Alphabet();
               }
            }
         };
         keyboardWrite = new CFG.Keyboard_Action_Write() {
            @Override
            public void action(String nChar) {
               if (!CFG.updateKeyboardCheck(nChar)) {
                  CFG.keybMess = CFG.keybMess + nChar;
                  if (CFG.keybMess.length() > 0) {
                     CFG.sSearch = CFG.keybMess;
                     CFG.menus.rebuildCreateScenario_Cores_AddCore_List();
                     CFG.menus.getCreateScenario_Cores_AddCore_Alphabet();
                  } else {
                     CFG.sSearch = null;
                     CFG.menus.rebuildCreateScenario_Cores_AddCore_List();
                     CFG.menus.getCreateScenario_Cores_AddCore_Alphabet();
                  }
               }
            }
         };
      } else if (menus.getInCreateScenario_Cores_AddCiv()) {
         keyboardSave = new CFG.Keyboard_Action() {
            @Override
            public void action() {
               if (CFG.keybMess.length() > 0) {
                  CFG.sSearch = CFG.keybMess;
                  CFG.menus.rebuildCreateScenario_Cores_AddCiv_List();
                  CFG.menus.getCreateScenario_Cores_AddCiv_Alphabet();
               } else {
                  CFG.sSearch = null;
                  CFG.menus.rebuildCreateScenario_Cores_AddCiv_List();
                  CFG.menus.getCreateScenario_Cores_AddCiv_Alphabet();
               }
            }
         };
         keyboardDelete = new CFG.Keyboard_Action() {
            @Override
            public void action() {
               if (CFG.keybMess.length() > 1) {
                  CFG.keybMess = CFG.keybMess.substring(0, CFG.keybMess.length() - 1);
               } else {
                  CFG.keybMess = "";
               }

               if (CFG.keybMess.length() > 0) {
                  CFG.sSearch = CFG.keybMess;
                  CFG.menus.rebuildCreateScenario_Cores_AddCiv_List();
                  CFG.menus.getCreateScenario_Cores_AddCiv_Alphabet();
               } else {
                  CFG.sSearch = null;
                  CFG.menus.rebuildCreateScenario_Cores_AddCiv_List();
                  CFG.menus.getCreateScenario_Cores_AddCiv_Alphabet();
               }
            }
         };
         keyboardWrite = new CFG.Keyboard_Action_Write() {
            @Override
            public void action(String nChar) {
               if (!CFG.updateKeyboardCheck(nChar)) {
                  CFG.keybMess = CFG.keybMess + nChar;
                  if (CFG.keybMess.length() > 0) {
                     CFG.sSearch = CFG.keybMess;
                     CFG.menus.rebuildCreateScenario_Cores_AddCiv_List();
                     CFG.menus.getCreateScenario_Cores_AddCiv_Alphabet();
                  } else {
                     CFG.sSearch = null;
                     CFG.menus.rebuildCreateScenario_Cores_AddCiv_List();
                     CFG.menus.getCreateScenario_Cores_AddCiv_Alphabet();
                  }
               }
            }
         };
      } else if (menus.getInUnions_AddCiv()) {
         keyboardSave = new CFG.Keyboard_Action() {
            @Override
            public void action() {
               if (CFG.keybMess.length() > 0) {
                  CFG.sSearch = CFG.keybMess;
                  CFG.menus.rebuildUnions_AddCiv_List();
                  CFG.menus.getUnions_AddCiv_Alphabet();
               } else {
                  CFG.sSearch = null;
                  CFG.menus.rebuildUnions_AddCiv_List();
                  CFG.menus.getUnions_AddCiv_Alphabet();
               }
            }
         };
         keyboardDelete = new CFG.Keyboard_Action() {
            @Override
            public void action() {
               if (CFG.keybMess.length() > 1) {
                  CFG.keybMess = CFG.keybMess.substring(0, CFG.keybMess.length() - 1);
               } else {
                  CFG.keybMess = "";
               }

               if (CFG.keybMess.length() > 0) {
                  CFG.sSearch = CFG.keybMess;
                  CFG.menus.rebuildUnions_AddCiv_List();
                  CFG.menus.getUnions_AddCiv_Alphabet();
               } else {
                  CFG.sSearch = null;
                  CFG.menus.rebuildUnions_AddCiv_List();
                  CFG.menus.getUnions_AddCiv_Alphabet();
               }
            }
         };
         keyboardWrite = new CFG.Keyboard_Action_Write() {
            @Override
            public void action(String nChar) {
               if (!CFG.updateKeyboardCheck(nChar)) {
                  CFG.keybMess = CFG.keybMess + nChar;
                  if (CFG.keybMess.length() > 0) {
                     CFG.sSearch = CFG.keybMess;
                     CFG.menus.rebuildUnions_AddCiv_List();
                     CFG.menus.getUnions_AddCiv_Alphabet();
                  } else {
                     CFG.sSearch = null;
                     CFG.menus.rebuildUnions_AddCiv_List();
                     CFG.menus.getUnions_AddCiv_Alphabet();
                  }
               }
            }
         };
      } else if (menus.getInCreateVassal_Select()) {
         keyboardSave = new CFG.Keyboard_Action() {
            @Override
            public void action() {
               if (CFG.keybMess.length() > 0) {
                  CFG.sSearch = CFG.keybMess;
                  CFG.menus.rebuildCreateVassal_SelectList();
                  CFG.menus.getCreateVassal_SelectAlphabet();
               } else {
                  CFG.sSearch = null;
                  CFG.menus.rebuildCreateVassal_SelectList();
                  CFG.menus.getCreateVassal_SelectAlphabet();
               }
            }
         };
         keyboardDelete = new CFG.Keyboard_Action() {
            @Override
            public void action() {
               if (CFG.keybMess.length() > 1) {
                  CFG.keybMess = CFG.keybMess.substring(0, CFG.keybMess.length() - 1);
               } else {
                  CFG.keybMess = "";
               }

               if (CFG.keybMess.length() > 0) {
                  CFG.sSearch = CFG.keybMess;
                  CFG.menus.rebuildCreateVassal_SelectList();
                  CFG.menus.getCreateVassal_SelectAlphabet();
               } else {
                  CFG.sSearch = null;
                  CFG.menus.rebuildCreateVassal_SelectList();
                  CFG.menus.getCreateVassal_SelectAlphabet();
               }
            }
         };
         keyboardWrite = new CFG.Keyboard_Action_Write() {
            @Override
            public void action(String nChar) {
               if (!CFG.updateKeyboardCheck(nChar)) {
                  CFG.keybMess = CFG.keybMess + nChar;
                  if (CFG.keybMess.length() > 0) {
                     CFG.sSearch = CFG.keybMess;
                     CFG.menus.rebuildCreateVassal_SelectList();
                     CFG.menus.getCreateVassal_SelectAlphabet();
                  } else {
                     CFG.sSearch = null;
                     CFG.menus.rebuildCreateVassal_SelectList();
                     CFG.menus.getCreateVassal_SelectAlphabet();
                  }
               }
            }
         };
      } else if (menus.getInNewGame_AddCiv_Select()) {
         keyboardSave = new CFG.Keyboard_Action() {
            @Override
            public void action() {
               if (CFG.keybMess.length() > 0) {
                  CFG.sSearch = CFG.keybMess;
                  CFG.menus.rebuildNewGame_AddCiv_SelectList();
                  CFG.menus.getNewGame_AddCiv_SelectAlphabet();
               } else {
                  CFG.sSearch = null;
                  CFG.menus.rebuildNewGame_AddCiv_SelectList();
                  CFG.menus.getNewGame_AddCiv_SelectAlphabet();
               }
            }
         };
         keyboardDelete = new CFG.Keyboard_Action() {
            @Override
            public void action() {
               if (CFG.keybMess.length() > 1) {
                  CFG.keybMess = CFG.keybMess.substring(0, CFG.keybMess.length() - 1);
               } else {
                  CFG.keybMess = "";
               }

               if (CFG.keybMess.length() > 0) {
                  CFG.sSearch = CFG.keybMess;
                  CFG.menus.rebuildNewGame_AddCiv_SelectList();
                  CFG.menus.getNewGame_AddCiv_SelectAlphabet();
               } else {
                  CFG.sSearch = null;
                  CFG.menus.rebuildNewGame_AddCiv_SelectList();
                  CFG.menus.getNewGame_AddCiv_SelectAlphabet();
               }
            }
         };
         keyboardWrite = new CFG.Keyboard_Action_Write() {
            @Override
            public void action(String nChar) {
               if (!CFG.updateKeyboardCheck(nChar)) {
                  CFG.keybMess = CFG.keybMess + nChar;
                  if (CFG.keybMess.length() > 0) {
                     CFG.sSearch = CFG.keybMess;
                     CFG.menus.rebuildNewGame_AddCiv_SelectList();
                     CFG.menus.getNewGame_AddCiv_SelectAlphabet();
                  } else {
                     CFG.sSearch = null;
                     CFG.menus.rebuildNewGame_AddCiv_SelectList();
                     CFG.menus.getNewGame_AddCiv_SelectAlphabet();
                  }
               }
            }
         };
      } else if (menus.getInMapEditor_FormableCivs_SelectFormable()) {
         keyboardSave = new CFG.Keyboard_Action() {
            @Override
            public void action() {
               if (CFG.keybMess.length() > 0) {
                  CFG.sSearch = CFG.keybMess;
                  CFG.menus.rebuildMapEditor_FormableCivs_SelectList();
                  CFG.menus.getMapEditor_FormableCivs_SelectAlphabet();
               } else {
                  CFG.sSearch = null;
                  CFG.menus.rebuildMapEditor_FormableCivs_SelectList();
                  CFG.menus.getMapEditor_FormableCivs_SelectAlphabet();
               }
            }
         };
         keyboardDelete = new CFG.Keyboard_Action() {
            @Override
            public void action() {
               if (CFG.keybMess.length() > 1) {
                  CFG.keybMess = CFG.keybMess.substring(0, CFG.keybMess.length() - 1);
               } else {
                  CFG.keybMess = "";
               }

               if (CFG.keybMess.length() > 0) {
                  CFG.sSearch = CFG.keybMess;
                  CFG.menus.rebuildMapEditor_FormableCivs_SelectList();
                  CFG.menus.getMapEditor_FormableCivs_SelectAlphabet();
               } else {
                  CFG.sSearch = null;
                  CFG.menus.rebuildMapEditor_FormableCivs_SelectList();
                  CFG.menus.getMapEditor_FormableCivs_SelectAlphabet();
               }
            }
         };
         keyboardWrite = new CFG.Keyboard_Action_Write() {
            @Override
            public void action(String nChar) {
               if (!CFG.updateKeyboardCheck(nChar)) {
                  CFG.keybMess = CFG.keybMess + nChar;
                  if (CFG.keybMess.length() > 0) {
                     CFG.sSearch = CFG.keybMess;
                     CFG.menus.rebuildMapEditor_FormableCivs_SelectList();
                     CFG.menus.getMapEditor_FormableCivs_SelectAlphabet();
                  } else {
                     CFG.sSearch = null;
                     CFG.menus.rebuildMapEditor_FormableCivs_SelectList();
                     CFG.menus.getMapEditor_FormableCivs_SelectAlphabet();
                  }
               }
            }
         };
      } else if (menus.getInGameCivs()) {
         keyboardSave = new CFG.Keyboard_Action() {
            @Override
            public void action() {
               if (CFG.keybMess.length() > 0) {
                  CFG.sSearch = CFG.keybMess;
                  CFG.menus.rebuildGameCivs_SelectList();
                  CFG.menus.getGameCivs_SelectAlphabet();
               } else {
                  CFG.sSearch = null;
                  CFG.menus.rebuildGameCivs_SelectList();
                  CFG.menus.getGameCivs_SelectAlphabet();
               }
            }
         };
         keyboardDelete = new CFG.Keyboard_Action() {
            @Override
            public void action() {
               if (CFG.keybMess.length() > 1) {
                  CFG.keybMess = CFG.keybMess.substring(0, CFG.keybMess.length() - 1);
               } else {
                  CFG.keybMess = "";
               }

               if (CFG.keybMess.length() > 0) {
                  CFG.sSearch = CFG.keybMess;
                  CFG.menus.rebuildGameCivs_SelectList();
                  CFG.menus.getGameCivs_SelectAlphabet();
               } else {
                  CFG.sSearch = null;
                  CFG.menus.rebuildGameCivs_SelectList();
                  CFG.menus.getGameCivs_SelectAlphabet();
               }
            }
         };
         keyboardWrite = new CFG.Keyboard_Action_Write() {
            @Override
            public void action(String nChar) {
               if (!CFG.updateKeyboardCheck(nChar)) {
                  CFG.keybMess = CFG.keybMess + nChar;
                  if (CFG.keybMess.length() > 0) {
                     CFG.sSearch = CFG.keybMess;
                     CFG.menus.rebuildGameCivs_SelectList();
                     CFG.menus.getGameCivs_SelectAlphabet();
                  } else {
                     CFG.sSearch = null;
                     CFG.menus.rebuildGameCivs_SelectList();
                     CFG.menus.getGameCivs_SelectAlphabet();
                  }
               }
            }
         };
      } else if (menus.getInGame_AddCiv_Select()) {
         keyboardSave = new CFG.Keyboard_Action() {
            @Override
            public void action() {
               if (CFG.keybMess.length() > 0) {
                  CFG.sSearch = CFG.keybMess;
                  CFG.menus.rebuildInGame_AddCiv_SelectList();
                  CFG.menus.getInGame_AddCiv_SelectAlphabet();
               } else {
                  CFG.sSearch = null;
                  CFG.menus.rebuildInGame_AddCiv_SelectList();
                  CFG.menus.getInGame_AddCiv_SelectAlphabet();
               }
            }
         };
         keyboardDelete = new CFG.Keyboard_Action() {
            @Override
            public void action() {
               if (CFG.keybMess.length() > 1) {
                  CFG.keybMess = CFG.keybMess.substring(0, CFG.keybMess.length() - 1);
               } else {
                  CFG.keybMess = "";
               }

               if (CFG.keybMess.length() > 0) {
                  CFG.sSearch = CFG.keybMess;
                  CFG.menus.rebuildInGame_AddCiv_SelectList();
                  CFG.menus.getInGame_AddCiv_SelectAlphabet();
               } else {
                  CFG.sSearch = null;
                  CFG.menus.rebuildInGame_AddCiv_SelectList();
                  CFG.menus.getInGame_AddCiv_SelectAlphabet();
               }
            }
         };
         keyboardWrite = new CFG.Keyboard_Action_Write() {
            @Override
            public void action(String nChar) {
               if (!CFG.updateKeyboardCheck(nChar)) {
                  CFG.keybMess = CFG.keybMess + nChar;
                  if (CFG.keybMess.length() > 0) {
                     CFG.sSearch = CFG.keybMess;
                     CFG.menus.rebuildInGame_AddCiv_SelectList();
                     CFG.menus.getInGame_AddCiv_SelectAlphabet();
                  } else {
                     CFG.sSearch = null;
                     CFG.menus.rebuildInGame_AddCiv_SelectList();
                     CFG.menus.getInGame_AddCiv_SelectAlphabet();
                  }
               }
            }
         };
      } else if (menus.getInMapEditor_FormableCivs()) {
         keyboardSave = new CFG.Keyboard_Action() {
            @Override
            public void action() {
               if (CFG.keybMess.length() > 0) {
                  CFG.sSearch = CFG.keybMess;
                  CFG.menus.rebuildMapEditor_FormableCivs();
                  CFG.menus.getMapEditor_FormableCivs_Alphabet();
               } else {
                  CFG.sSearch = null;
                  CFG.menus.rebuildMapEditor_FormableCivs();
                  CFG.menus.getMapEditor_FormableCivs_Alphabet();
               }
            }
         };
         keyboardDelete = new CFG.Keyboard_Action() {
            @Override
            public void action() {
               if (CFG.keybMess.length() > 1) {
                  CFG.keybMess = CFG.keybMess.substring(0, CFG.keybMess.length() - 1);
               } else {
                  CFG.keybMess = "";
               }

               if (CFG.keybMess.length() > 0) {
                  CFG.sSearch = CFG.keybMess;
                  CFG.menus.rebuildMapEditor_FormableCivs();
                  CFG.menus.getMapEditor_FormableCivs_Alphabet();
               } else {
                  CFG.sSearch = null;
                  CFG.menus.rebuildMapEditor_FormableCivs();
                  CFG.menus.getMapEditor_FormableCivs_Alphabet();
               }
            }
         };
         keyboardWrite = new CFG.Keyboard_Action_Write() {
            @Override
            public void action(String nChar) {
               if (!CFG.updateKeyboardCheck(nChar)) {
                  CFG.keybMess = CFG.keybMess + nChar;
                  if (CFG.keybMess.length() > 0) {
                     CFG.sSearch = CFG.keybMess;
                     CFG.menus.rebuildMapEditor_FormableCivs();
                     CFG.menus.getMapEditor_FormableCivs_Alphabet();
                  } else {
                     CFG.sSearch = null;
                     CFG.menus.rebuildMapEditor_FormableCivs();
                     CFG.menus.getMapEditor_FormableCivs_Alphabet();
                  }
               }
            }
         };
      } else if (menus.getInLeaders()) {
         keyboardSave = new CFG.Keyboard_Action() {
            @Override
            public void action() {
               if (CFG.keybMess.length() > 0) {
                  CFG.sSearch = CFG.keybMess;
                  CFG.menus.rebuildLeaders();
                  CFG.menus.getLeaders_Alphabet();
               } else {
                  CFG.sSearch = null;
                  CFG.menus.rebuildLeaders();
                  CFG.menus.getLeaders_Alphabet();
               }
            }
         };
         keyboardDelete = new CFG.Keyboard_Action() {
            @Override
            public void action() {
               if (CFG.keybMess.length() > 1) {
                  CFG.keybMess = CFG.keybMess.substring(0, CFG.keybMess.length() - 1);
               } else {
                  CFG.keybMess = "";
               }

               if (CFG.keybMess.length() > 0) {
                  CFG.sSearch = CFG.keybMess;
                  CFG.menus.rebuildLeaders();
                  CFG.menus.getLeaders_Alphabet();
               } else {
                  CFG.sSearch = null;
                  CFG.menus.rebuildLeaders();
                  CFG.menus.getLeaders_Alphabet();
               }
            }
         };
         keyboardWrite = new CFG.Keyboard_Action_Write() {
            @Override
            public void action(String nChar) {
               if (!CFG.updateKeyboardCheck(nChar)) {
                  CFG.keybMess = CFG.keybMess + nChar;
                  if (CFG.keybMess.length() > 0) {
                     CFG.sSearch = CFG.keybMess;
                     CFG.menus.rebuildLeaders();
                     CFG.menus.getLeaders_Alphabet();
                  } else {
                     CFG.sSearch = null;
                     CFG.menus.rebuildLeaders();
                     CFG.menus.getLeaders_Alphabet();
                  }
               }
            }
         };
      } else if (menus.getInLeadersCreateScenario()) {
         keyboardSave = new CFG.Keyboard_Action() {
            @Override
            public void action() {
               if (CFG.keybMess.length() > 0) {
                  CFG.sSearch = CFG.keybMess;
                  CFG.menus.rebuildLeadersCreateScenario();
                  CFG.menus.getLeaders_AlphabetCreateScenario();
               } else {
                  CFG.sSearch = null;
                  CFG.menus.rebuildLeadersCreateScenario();
                  CFG.menus.getLeaders_AlphabetCreateScenario();
               }
            }
         };
         keyboardDelete = new CFG.Keyboard_Action() {
            @Override
            public void action() {
               if (CFG.keybMess.length() > 1) {
                  CFG.keybMess = CFG.keybMess.substring(0, CFG.keybMess.length() - 1);
               } else {
                  CFG.keybMess = "";
               }

               if (CFG.keybMess.length() > 0) {
                  CFG.sSearch = CFG.keybMess;
                  CFG.menus.rebuildLeadersCreateScenario();
                  CFG.menus.getLeaders_AlphabetCreateScenario();
               } else {
                  CFG.sSearch = null;
                  CFG.menus.rebuildLeadersCreateScenario();
                  CFG.menus.getLeaders_AlphabetCreateScenario();
               }
            }
         };
         keyboardWrite = new CFG.Keyboard_Action_Write() {
            @Override
            public void action(String nChar) {
               if (!CFG.updateKeyboardCheck(nChar)) {
                  CFG.keybMess = CFG.keybMess + nChar;
                  if (CFG.keybMess.length() > 0) {
                     CFG.sSearch = CFG.keybMess;
                     CFG.menus.rebuildLeadersCreateScenario();
                     CFG.menus.getLeaders_AlphabetCreateScenario();
                  } else {
                     CFG.sSearch = null;
                     CFG.menus.rebuildLeadersCreateScenario();
                     CFG.menus.getLeaders_AlphabetCreateScenario();
                  }
               }
            }
         };
      } else if (menus.getInMapEditor_FormableCivs_SelectClaimant()) {
         keyboardSave = new CFG.Keyboard_Action() {
            @Override
            public void action() {
               if (CFG.keybMess.length() > 0) {
                  CFG.sSearch = CFG.keybMess;
                  CFG.menus.rebuildMapEditor_FormableCivs_SelectClaimantList();
                  CFG.menus.getMapEditor_FormableCivs_SelectClaimantAlphabet();
               } else {
                  CFG.sSearch = null;
                  CFG.menus.rebuildMapEditor_FormableCivs_SelectClaimantList();
                  CFG.menus.getMapEditor_FormableCivs_SelectClaimantAlphabet();
               }
            }
         };
         keyboardDelete = new CFG.Keyboard_Action() {
            @Override
            public void action() {
               if (CFG.keybMess.length() > 1) {
                  CFG.keybMess = CFG.keybMess.substring(0, CFG.keybMess.length() - 1);
               } else {
                  CFG.keybMess = "";
               }

               if (CFG.keybMess.length() > 0) {
                  CFG.sSearch = CFG.keybMess;
                  CFG.menus.rebuildMapEditor_FormableCivs_SelectClaimantList();
                  CFG.menus.getMapEditor_FormableCivs_SelectClaimantAlphabet();
               } else {
                  CFG.sSearch = null;
                  CFG.menus.rebuildMapEditor_FormableCivs_SelectClaimantList();
                  CFG.menus.getMapEditor_FormableCivs_SelectClaimantAlphabet();
               }
            }
         };
         keyboardWrite = new CFG.Keyboard_Action_Write() {
            @Override
            public void action(String nChar) {
               if (!CFG.updateKeyboardCheck(nChar)) {
                  CFG.keybMess = CFG.keybMess + nChar;
                  if (CFG.keybMess.length() > 0) {
                     CFG.sSearch = CFG.keybMess;
                     CFG.menus.rebuildMapEditor_FormableCivs_SelectClaimantList();
                     CFG.menus.getMapEditor_FormableCivs_SelectClaimantAlphabet();
                  } else {
                     CFG.sSearch = null;
                     CFG.menus.rebuildMapEditor_FormableCivs_SelectClaimantList();
                     CFG.menus.getMapEditor_FormableCivs_SelectClaimantAlphabet();
                  }
               }
            }
         };
      } else if (menus.getInLeader_Edit_SelectCivs()) {
         keyboardSave = new CFG.Keyboard_Action() {
            @Override
            public void action() {
               if (CFG.keybMess.length() > 0) {
                  CFG.sSearch = CFG.keybMess;
                  CFG.menus.rebuildLeader_Edit_SelectCivs_List();
                  CFG.menus.getLeaders_SelectCivs_Alphabet();
               } else {
                  CFG.sSearch = null;
                  CFG.menus.rebuildLeader_Edit_SelectCivs_List();
                  CFG.menus.getLeaders_SelectCivs_Alphabet();
               }
            }
         };
         keyboardDelete = new CFG.Keyboard_Action() {
            @Override
            public void action() {
               if (CFG.keybMess.length() > 1) {
                  CFG.keybMess = CFG.keybMess.substring(0, CFG.keybMess.length() - 1);
               } else {
                  CFG.keybMess = "";
               }

               if (CFG.keybMess.length() > 0) {
                  CFG.sSearch = CFG.keybMess;
                  CFG.menus.rebuildLeader_Edit_SelectCivs_List();
                  CFG.menus.getLeaders_SelectCivs_Alphabet();
               } else {
                  CFG.sSearch = null;
                  CFG.menus.rebuildLeader_Edit_SelectCivs_List();
                  CFG.menus.getLeaders_SelectCivs_Alphabet();
               }
            }
         };
         keyboardWrite = new CFG.Keyboard_Action_Write() {
            @Override
            public void action(String nChar) {
               if (!CFG.updateKeyboardCheck(nChar)) {
                  CFG.keybMess = CFG.keybMess + nChar;
                  if (CFG.keybMess.length() > 0) {
                     CFG.sSearch = CFG.keybMess;
                     CFG.menus.rebuildLeader_Edit_SelectCivs_List();
                     CFG.menus.getLeaders_SelectCivs_Alphabet();
                  } else {
                     CFG.sSearch = null;
                     CFG.menus.rebuildLeader_Edit_SelectCivs_List();
                     CFG.menus.getLeaders_SelectCivs_Alphabet();
                  }
               }
            }
         };
      } else if (menus.getInRandomGame_Civilizations_Select()) {
         keyboardSave = new CFG.Keyboard_Action() {
            @Override
            public void action() {
               if (CFG.keybMess.length() > 0) {
                  CFG.sSearch = CFG.keybMess;
                  CFG.menus.rebuildRandomGame_Civilizations_SelectList();
                  CFG.menus.getRandomGame_Civilizations_SelectAlphabet();
               } else {
                  CFG.sSearch = null;
                  CFG.menus.rebuildRandomGame_Civilizations_SelectList();
                  CFG.menus.getRandomGame_Civilizations_SelectAlphabet();
               }
            }
         };
         keyboardDelete = new CFG.Keyboard_Action() {
            @Override
            public void action() {
               if (CFG.keybMess.length() > 1) {
                  CFG.keybMess = CFG.keybMess.substring(0, CFG.keybMess.length() - 1);
               } else {
                  CFG.keybMess = "";
               }

               if (CFG.keybMess.length() > 0) {
                  CFG.sSearch = CFG.keybMess;
                  CFG.menus.rebuildRandomGame_Civilizations_SelectList();
                  CFG.menus.getRandomGame_Civilizations_SelectAlphabet();
               } else {
                  CFG.sSearch = null;
                  CFG.menus.rebuildRandomGame_Civilizations_SelectList();
                  CFG.menus.getRandomGame_Civilizations_SelectAlphabet();
               }
            }
         };
         keyboardWrite = new CFG.Keyboard_Action_Write() {
            @Override
            public void action(String nChar) {
               if (!CFG.updateKeyboardCheck(nChar)) {
                  CFG.keybMess = CFG.keybMess + nChar;
                  if (CFG.keybMess.length() > 0) {
                     CFG.sSearch = CFG.keybMess;
                     CFG.menus.rebuildRandomGame_Civilizations_SelectList();
                     CFG.menus.getRandomGame_Civilizations_SelectAlphabet();
                  } else {
                     CFG.sSearch = null;
                     CFG.menus.rebuildRandomGame_Civilizations_SelectList();
                     CFG.menus.getRandomGame_Civilizations_SelectAlphabet();
                  }
               }
            }
         };
      } else if (menus.getInCreateScenario_Events_SelectCiv()) {
         keyboardSave = new CFG.Keyboard_Action() {
            @Override
            public void action() {
               if (CFG.keybMess.length() > 0) {
                  CFG.sSearch = CFG.keybMess;
                  CFG.menus.rebuildCreateScenario_Events_SelectCiv_List();
                  CFG.menus.getCreateScenario_Events_SelectCiv_Alphabet();
               } else {
                  CFG.sSearch = null;
                  CFG.menus.rebuildCreateScenario_Events_SelectCiv_List();
                  CFG.menus.getCreateScenario_Events_SelectCiv_Alphabet();
               }
            }
         };
         keyboardDelete = new CFG.Keyboard_Action() {
            @Override
            public void action() {
               if (CFG.keybMess.length() > 1) {
                  CFG.keybMess = CFG.keybMess.substring(0, CFG.keybMess.length() - 1);
               } else {
                  CFG.keybMess = "";
               }

               if (CFG.keybMess.length() > 0) {
                  CFG.sSearch = CFG.keybMess;
                  CFG.menus.rebuildCreateScenario_Events_SelectCiv_List();
                  CFG.menus.getCreateScenario_Events_SelectCiv_Alphabet();
               } else {
                  CFG.sSearch = null;
                  CFG.menus.rebuildCreateScenario_Events_SelectCiv_List();
                  CFG.menus.getCreateScenario_Events_SelectCiv_Alphabet();
               }
            }
         };
         keyboardWrite = new CFG.Keyboard_Action_Write() {
            @Override
            public void action(String nChar) {
               if (!CFG.updateKeyboardCheck(nChar)) {
                  CFG.keybMess = CFG.keybMess + nChar;
                  if (CFG.keybMess.length() > 0) {
                     CFG.sSearch = CFG.keybMess;
                     CFG.menus.rebuildCreateScenario_Events_SelectCiv_List();
                     CFG.menus.getCreateScenario_Events_SelectCiv_Alphabet();
                  } else {
                     CFG.sSearch = null;
                     CFG.menus.rebuildCreateScenario_Events_SelectCiv_List();
                     CFG.menus.getCreateScenario_Events_SelectCiv_Alphabet();
                  }
               }
            }
         };
      } else if (menus.getInCreateScenario_Events_AddCiv()) {
         keyboardSave = new CFG.Keyboard_Action() {
            @Override
            public void action() {
               if (CFG.keybMess.length() > 0) {
                  CFG.sSearch = CFG.keybMess;
                  CFG.menus.rebuildCreateScenario_Events_AddCiv_List();
                  CFG.menus.getCreateScenario_Events_AddCiv_Alphabet();
               } else {
                  CFG.sSearch = null;
                  CFG.menus.rebuildCreateScenario_Events_AddCiv_List();
                  CFG.menus.getCreateScenario_Events_AddCiv_Alphabet();
               }
            }
         };
         keyboardDelete = new CFG.Keyboard_Action() {
            @Override
            public void action() {
               if (CFG.keybMess.length() > 1) {
                  CFG.keybMess = CFG.keybMess.substring(0, CFG.keybMess.length() - 1);
               } else {
                  CFG.keybMess = "";
               }

               if (CFG.keybMess.length() > 0) {
                  CFG.sSearch = CFG.keybMess;
                  CFG.menus.rebuildCreateScenario_Events_AddCiv_List();
                  CFG.menus.getCreateScenario_Events_AddCiv_Alphabet();
               } else {
                  CFG.sSearch = null;
                  CFG.menus.rebuildCreateScenario_Events_AddCiv_List();
                  CFG.menus.getCreateScenario_Events_AddCiv_Alphabet();
               }
            }
         };
         keyboardWrite = new CFG.Keyboard_Action_Write() {
            @Override
            public void action(String nChar) {
               if (!CFG.updateKeyboardCheck(nChar)) {
                  CFG.keybMess = CFG.keybMess + nChar;
                  if (CFG.keybMess.length() > 0) {
                     CFG.sSearch = CFG.keybMess;
                     CFG.menus.rebuildCreateScenario_Events_AddCiv_List();
                     CFG.menus.getCreateScenario_Events_AddCiv_Alphabet();
                  } else {
                     CFG.sSearch = null;
                     CFG.menus.rebuildCreateScenario_Events_AddCiv_List();
                     CFG.menus.getCreateScenario_Events_SelectCiv_Alphabet();
                  }
               }
            }
         };
      } else if (menus.getInCreateCity()) {
         keyboardSave = new CFG.Keyboard_Action() {
            @Override
            public void action() {
               CFG.menus
                  .getActiveMenu()
                  .get(CFG.menus.getKeyboardActiveSliderMenuID())
                  .getMenuElem(CFG.menus.getKeyboardActiveMenuElementID())
                  .setTextE(CFG.keybMess);
               CFG.editorCity.setCityName(CFG.keybMess);
               CFG.menus.getCreateCity_UpdateSaveButton();
            }
         };
         keyboardDelete = new CFG.Keyboard_Action() {
            @Override
            public void action() {
               if (CFG.keybMess.length() > 1) {
                  CFG.keybMess = CFG.keybMess.substring(0, CFG.keybMess.length() - 1);
               } else {
                  CFG.keybMess = "";
               }

               CFG.keyboardSave.action();
               CFG.menus.getCreateCity_UpdateSaveButton();
            }
         };
         updateKeyboard_DefaultWrite();
      } else {
         keyboardSave = new CFG.Keyboard_Action() {
            @Override
            public void action() {
               CFG.menus
                  .getActiveMenu()
                  .get(CFG.menus.getKeyboardActiveSliderMenuID())
                  .getMenuElem(CFG.menus.getKeyboardActiveMenuElementID())
                  .setTextE(CFG.keybMess);
            }
         };
         keyboardDelete = new CFG.Keyboard_Action() {
            @Override
            public void action() {
               if (CFG.keybMess.length() > 1) {
                  CFG.keybMess = CFG.keybMess.substring(0, CFG.keybMess.length() - 1);
               } else {
                  CFG.keybMess = "";
               }
            }
         };
         updateKeyboard_DefaultWrite();
      }
   }

   private static final void updateKeyboard_DefaultWrite() {
      keyboardWrite = new CFG.Keyboard_Action_Write() {
         @Override
         public void action(String nChar) {
            if (!CFG.updateKeyboardCheck(nChar)) {
               CFG.keybMess = CFG.keybMess + nChar;
            }
         }
      };
   }

   public static boolean updateKeyboardCheck(String nChar) {
      return "\n".equals(nChar) || "\r".equals(nChar) || "\\r\\n".equals(nChar);
   }

   private static final int getKeyboardMessage_RGB() {
      try {
         int nRGB = Integer.parseInt(keybMess.substring(3, keybMess.length()));
         if (nRGB > 255) {
            nRGB = 255;
         } else if (nRGB < 0) {
            nRGB = 0;
         }

         return nRGB;
      } catch (IllegalArgumentException ex) {
         if (LOGs) {
            exceptionStack(ex);
         }
      } catch (StringIndexOutOfBoundsException ex) {
         if (LOGs) {
            exceptionStack(ex);
         }
      }

      return 0;
   }

   public static final void drawRect(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, int nHeight) {
      IMGManager.getIMG(Images.pix255).drawO(oSB, nPosX, nPosY, nWidth, 1);
      IMGManager.getIMG(Images.pix255).drawO(oSB, nPosX, nPosY + nHeight - 1, nWidth, 1);
      IMGManager.getIMG(Images.pix255).drawO(oSB, nPosX, nPosY + 1, 1, nHeight - 2);
      IMGManager.getIMG(Images.pix255).drawO(oSB, nPosX + nWidth, nPosY, 1, nHeight);
   }

   public static final void drawRect_InfoBox_Right_Title(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, int nHeight) {
      oSB.setColor(new Color(COLOR_GRADIENT_DARK_BLUE.r, COLOR_GRADIENT_DARK_BLUE.g, COLOR_GRADIENT_DARK_BLUE.b, 0.35F));
      IMGManager.getIMG(Images.pix255).draw2O(oSB, nPosX, nPosY - IMGManager.getIMG(Images.pix255).getHeight(), nWidth, nHeight);
      oSB.setColor(new Color(COLOR_BOX_GRADIENT.r, COLOR_BOX_GRADIENT.g, COLOR_BOX_GRADIENT.b, 0.525F));
      IMGManager.getIMG(Images.sliderGradient)
         .drawO(oSB, nPosX, nPosY - IMGManager.getIMG(Images.sliderGradient).getHeight(), nWidth / 2, nHeight, false, false);
      oSB.setColor(new Color(COLOR_BOX_GRADIENT.r, COLOR_BOX_GRADIENT.g, COLOR_BOX_GRADIENT.b, 0.525F));
      IMGManager.getIMG(Images.sliderGradient)
         .drawO(oSB, nPosX + nWidth - nWidth / 2, nPosY - IMGManager.getIMG(Images.sliderGradient).getHeight(), nWidth / 2, nHeight, true, false);
      oSB.setColor(0.0F, 0.0F, 0.0F, 0.45F);
      IMGManager.getIMG(Images.gradient).drawO(oSB, nPosX, nPosY - IMGManager.getIMG(Images.gradient).getHeight(), nWidth, nHeight / 5);
      oSB.setColor(0.0F, 0.0F, 0.0F, 0.375F);
      IMGManager.getIMG(Images.gradient)
         .drawO(oSB, nPosX, nPosY + nHeight - nHeight / 5 - IMGManager.getIMG(Images.gradient).getHeight(), nWidth, nHeight / 5, false, true);
      oSB.setColor(COLOR_NEW_GAME_EDGE_LINE2);
      IMGManager.getIMG(Images.pix255).drawO(oSB, nPosX, nPosY - IMGManager.getIMG(Images.pix255).getHeight(), nWidth, 1, true, false);
      IMGManager.getIMG(Images.pix255).drawO(oSB, nPosX, nPosY + nHeight - 1 - IMGManager.getIMG(Images.pix255).getHeight(), nWidth, 1, true, false);
      oSB.setColor(0.0F, 0.0F, 0.0F, 0.55F);
      IMGManager.getIMG(Images.pix255).drawO(oSB, nPosX, nPosY - IMGManager.getIMG(Images.pix255).getHeight() + 1, nWidth, 1, true, false);
      IMGManager.getIMG(Images.pix255).drawO(oSB, nPosX, nPosY + nHeight - 2 - IMGManager.getIMG(Images.pix255).getHeight(), nWidth, 1, true, false);
      oSB.setColor(Color.WHITE);
   }

   public static final void drawRect_InfoBox_Right_Title2(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, int nHeight) {
      oSB.setColor(new Color(COLOR_GRADIENT_DARK_BLUE.r, COLOR_GRADIENT_DARK_BLUE.g, COLOR_GRADIENT_DARK_BLUE.b, 0.75F));
      IMGManager.getIMG(Images.pix255).draw2O(oSB, nPosX, nPosY - IMGManager.getIMG(Images.pix255).getHeight(), nWidth, nHeight);
      oSB.setColor(new Color(COLOR_BOX_GRADIENT.r, COLOR_BOX_GRADIENT.g, COLOR_BOX_GRADIENT.b, 0.525F));
      IMGManager.getIMG(Images.sliderGradient)
         .drawO(oSB, nPosX, nPosY - IMGManager.getIMG(Images.sliderGradient).getHeight(), nWidth / 2, nHeight, false, false);
      oSB.setColor(new Color(COLOR_BOX_GRADIENT.r, COLOR_BOX_GRADIENT.g, COLOR_BOX_GRADIENT.b, 0.525F));
      IMGManager.getIMG(Images.sliderGradient)
         .drawO(oSB, nPosX + nWidth - nWidth / 2, nPosY - IMGManager.getIMG(Images.sliderGradient).getHeight(), nWidth / 2, nHeight, true, false);
      oSB.setColor(0.0F, 0.0F, 0.0F, 0.45F);
      IMGManager.getIMG(Images.gradient).drawO(oSB, nPosX, nPosY - IMGManager.getIMG(Images.gradient).getHeight(), nWidth, nHeight / 5);
      oSB.setColor(0.0F, 0.0F, 0.0F, 0.375F);
      IMGManager.getIMG(Images.gradient)
         .drawO(oSB, nPosX, nPosY + nHeight - nHeight / 5 - IMGManager.getIMG(Images.gradient).getHeight(), nWidth, nHeight / 5, false, true);
      oSB.setColor(COLOR_NEW_GAME_EDGE_LINE2);
      IMGManager.getIMG(Images.pix255).drawO(oSB, nPosX, nPosY - IMGManager.getIMG(Images.pix255).getHeight(), nWidth, 1, true, false);
      IMGManager.getIMG(Images.pix255).drawO(oSB, nPosX, nPosY + nHeight - 1 - IMGManager.getIMG(Images.pix255).getHeight(), nWidth, 1, true, false);
      oSB.setColor(0.0F, 0.0F, 0.0F, 0.55F);
      IMGManager.getIMG(Images.pix255).drawO(oSB, nPosX, nPosY - IMGManager.getIMG(Images.pix255).getHeight() + 1, nWidth, 1, true, false);
      IMGManager.getIMG(Images.pix255).drawO(oSB, nPosX, nPosY + nHeight - 2 - IMGManager.getIMG(Images.pix255).getHeight(), nWidth, 1, true, false);
      oSB.setColor(Color.WHITE);
   }

   public static final byte[] serialize(Object obj) throws IOException {
      ByteArrayOutputStream b = new ByteArrayOutputStream();
      ObjectOutputStream o = new ObjectOutputStream(b);
      o.writeObject(obj);
      return b.toByteArray();
   }

   public static final Object deserialize(byte[] bytes) throws IOException, ClassNotFoundException {
      b = new ByteArrayInputStream(bytes);
      o = new ObjectInputStream(b);
      return o.readUnshared();
   }

   public static final void createUnionCivs(int nCivA, int nCivB) {
      if (nCivA != nCivB && nCivA > 0 && nCivB > 0 && nCivA < core.getCivsSize() && nCivB < core.getCivsSize() && !core.getCivsAtWar(nCivA, nCivB)) {
         if (!core.getCiv(nCivA).getIsPlayer() && (core.getCiv(nCivB).getIsPlayer() || core.getCiv(nCivA).getNumOfProvs() < core.getCiv(nCivB).getNumOfProvs())
            )
          {
            int tempD = nCivA;
            nCivA = nCivB;
            nCivB = tempD;
         }

         int i = 0;

         while (i < core.getCiv(nCivB).getNumOfProvs()) {
            core.getProv(core.getCiv(nCivB).getProvID(i)).getCores().addNewCore(nCivA, GameCalendar.TURNID);

            try {
               for (int j = 0; j < core.getProv(core.getCiv(nCivB).getProvID(i)).getPop().getNatsSize(); j++) {
                  if (core.getProv(core.getCiv(nCivB).getProvID(i)).getPop().getCivID(j) == nCivB) {
                     core.getProv(core.getCiv(nCivB).getProvID(i))
                        .getPop()
                        .setPopulationOfCivID(
                           nCivA,
                           core.getProv(core.getCiv(nCivB).getProvID(i)).getPop().getPopulationOfCivID(nCivA)
                              + core.getProv(core.getCiv(nCivB).getProvID(i)).getPop().getPopulationOfCivID(nCivB)
                        );
                     core.getProv(core.getCiv(nCivB).getProvID(i)).getPop().setPopulationOfCivID(nCivB, 0);
                  }
               }
            } catch (Exception ex) {
               exceptionStack(ex);
            }

            try {
               int nProvID = core.getCiv(nCivB).getProvID(i);
               int nArmyA = core.getProv(core.getCiv(nCivB).getProvID(i)).getArmyCivID1(nCivA);
               int nArmyB = core.getProv(core.getCiv(nCivB).getProvID(i)).getArmyCivID1(nCivB);
               core.getProv(core.getCiv(nCivB).getProvID(i)).updateArmy4(nCivA, 0);
               core.getProv(core.getCiv(nCivB).getProvID(i)).updateArmy4(nCivB, 0);
               core.getProv(core.getCiv(nCivB).getProvID(i)).setTrueOwnerOfProv(nCivA);
               core.getProv(core.getCiv(nCivB).getProvID(i)).setCivId(nCivA, false);
               core.getProv(nProvID).updateArmy4(nCivA, nArmyA + nArmyB);
            } catch (Exception ex) {
               exceptionStack(ex);
            }
         }

         String nUnionTag = unionsManager.getUnionTag(core.getCiv(nCivA).getCivTag() + ";" + core.getCiv(nCivB).getCivTag());
         boolean generateFlag = false;
         if (nUnionTag.length() == 0) {
            String var19 = core.getCiv(nCivA).getCivTag() + ";" + core.getCiv(nCivB).getCivTag();
            generateFlag = true;
            core.getCiv(nCivA).setR((int)(core.getCiv(nCivA).getR() / 2.0F + core.getCiv(nCivB).getR() / 2.0F));
            core.getCiv(nCivA).setG((int)(core.getCiv(nCivA).getG() / 2.0F + core.getCiv(nCivB).getG() / 2.0F));
            core.getCiv(nCivA).setB((int)(core.getCiv(nCivA).getB() / 2.0F + core.getCiv(nCivB).getB() / 2.0F));
            core.getCiv(nCivA).setCivTag(var19);
         } else {
            core.getCiv(nCivA).setCivTag(nUnionTag);
            palletManager.loadCivilizationStandardColor(nCivA);
         }

         try {
            for (int ix = 1; ix < core.getCivsSize(); ix++) {
               if (core.getCiv(ix).getPuppetOfCiv() == nCivB && nCivB != ix) {
                  core.getCiv(ix).setPuppetOfCivId(nCivA);
               }
            }
         } catch (Exception ex) {
            exceptionStack(ex);
         }

         try {
            if (core.getActiveProvID() >= 0) {
               int tD = core.getActiveProvID();
               core.setActiveProvID(-1);
               core.setActiveProvID(tD);
            }
         } catch (Exception ex) {
            exceptionStack(ex);
         }

         try {
            if (core.getCiv(nCivB).getAlliance() > 0) {
               core.getAlliance(core.getCiv(nCivB).getAlliance()).removeCivilization(nCivB);
               core.getCiv(nCivB).setAlliance(0);
            }
         } catch (Exception ex) {
            exceptionStack(ex);
         }

         Core.addSimpleTask(new Core.SimpleTask("buildCivilizationRegions" + nCivA, nCivA) {
            @Override
            public void update() {
               try {
                  CFG.core.buildCivilizationRegions(this.id);
               } catch (Exception var2) {
               }
            }
         });

         try {
            for (int ix = 0; ix < core.getCiv(nCivA).getNumOfProvs(); ix++) {
               core.getProv(core.getCiv(nCivA).getProvID(ix)).setFromCivID(0);
            }
         } catch (Exception var14) {
         }

         for (int ix = 0; ix < core.getCiv(nCivB).getArmyInAnotherProvinceSize(); ix++) {
            core.getProv(core.getCiv(nCivB).getArmyInAnotherProviP(ix))
               .updateArmy4(
                  nCivA,
                  core.getProv(core.getCiv(nCivB).getArmyInAnotherProviP(ix)).getArmyCivID1(nCivA)
                     + core.getProv(core.getCiv(nCivB).getArmyInAnotherProviP(ix)).getArmyCivID1(nCivB)
               );
            core.getProv(core.getCiv(nCivB).getArmyInAnotherProviP(ix)).updateArmy4(nCivB, 0);
         }

         core.getCiv(nCivA).setNumberOfUnits(0);
         core.getCiv(nCivB).setNumberOfUnits(0);
         core.getCiv(nCivA).updateNumberOfUnits();
         if (core.getPlayerIDbyCivID(nCivB) >= 0) {
            core.removePlayer(core.getPlayerIDbyCivID(nCivB));
            core.getCiv(nCivB).setIsPlayer(false);
            PLAYER_TURN_ID = core.getPlayerIDbyCivID(nCivA);
         }

         for (int ix = 0; ix < core.getCiv(nCivB).moveUnitsSize(); ix++) {
            core.getCiv(nCivA)
               .newMove(
                  core.getCiv(nCivB).getMoveUnits(ix).getFromProviID(),
                  core.getCiv(nCivB).getMoveUnits(ix).getToProvID(),
                  core.getCiv(nCivB).getMoveUnits(ix).getNumberOfUnits(),
                  true
               );
         }

         for (int ix = 0; ix < core.getCiv(nCivB).getMoveUnitsPlunderSize(); ix++) {
            core.getCiv(nCivA)
               .newPlunder(core.getCiv(nCivB).getMoveUnitsPlunder(ix).getFromProvinceID(), core.getCiv(nCivB).getMoveUnitsPlunder(ix).getNumOfUnits());
         }

         for (int ix = 0; ix < core.getCiv(nCivB).getRecruitArmySize(); ix++) {
            core.getCiv(nCivA).recruitArmy(core.getCiv(nCivB).getRecruitArmy(ix).getProvinceID(), core.getCiv(nCivB).getRecruitArmy(ix).getArmy());
         }

         for (int ix = 0; ix < core.getCiv(nCivB).getConstructionsSize(); ix++) {
            core.getCiv(nCivA).addNewConstruction(core.getCiv(nCivB).getConstruction(ix));
         }

         core.getCiv(nCivB).clearConstructions();
         core.getCiv(nCivB).clearMoveUnits();
         core.getCiv(nCivB).clearMoveUnits_Plunder();
         core.getCiv(nCivB).clearRegroupArmy();
         core.getCiv(nCivB).clearRecruitArmy();
         core.getCiv(nCivA).setGold(core.getCiv(nCivA).getGold() + core.getCiv(nCivB).getGold());
         core.getCiv(nCivB).setGold(0L);
         gameNewGame.updateFormableCivilizations(nCivA);
         gameNewGame.updateFormableCivilizations(nCivB);
         if (core.getCiv(nCivB).getCapitalProvID() >= 0) {
            for (int k = 0; k < core.getProv(core.getCiv(nCivB).getCapitalProvID()).getCitiesSize(); k++) {
               if (core.getProv(core.getCiv(nCivB).getCapitalProvID()).getCit(k).getCityLevel() == getEditorCityLevel(0)) {
                  core.getProv(core.getCiv(nCivB).getCapitalProvID()).getCit(k).setCityLevel(getEditorCityLevel(1));
               }
            }

            core.getProv(core.getCiv(nCivB).getCapitalProvID()).setIsCapital(false);
         }

         for (int ix = 1; ix < core.getCivsSize(); ix++) {
            if (ix != nCivB && ix != nCivA && core.getCiv(ix).getNumOfProvs() > 0) {
               if (core.getCivsAtWar(ix, nCivB)) {
                  int nWarID = core.getWarID(ix, nCivB);
                  if (nWarID >= 0 && nWarID < core.getWarsSize()) {
                     if (core.getCivsAtWar(ix, nCivA)) {
                        core.getWar(nWarID).updateAfterUnion(nCivA, nCivB);
                     } else {
                        core.war_CheckDiplomacy(ix, nCivA);
                        core.setCivRelationOfCivBWar(ix, nCivA, GameValues.gvDiplomacy.RELATION_AT_WAR);
                        core.setCivRelationOfCivBWar(nCivA, ix, GameValues.gvDiplomacy.RELATION_AT_WAR);
                        core.getWar(nWarID).updateAfterUnion(nCivA, nCivB);
                     }
                  }
               } else if (!core.getCivsAtWar(ix, nCivA)) {
                  core.setCivRelationOfCivB(nCivA, ix, (core.getCivRelationOfCivB(nCivA, ix) + core.getCivRelationOfCivB(nCivB, ix)) / 2.0F);
                  core.setCivRelationOfCivB(ix, nCivA, (core.getCivRelationOfCivB(ix, nCivA) + core.getCivRelationOfCivB(ix, nCivB)) / 2.0F);
               }
            }
         }

         if (!core.getCiv(nCivA).getIsPlayer()) {
            core.getCiv(nCivA).buildCivPersonality();

            try {
               if (core.getCiv(nCivA).getCivId() != core.getCiv(nCivA).getPuppetOfCiv() && core.getCiv(core.getCiv(nCivA).getPuppetOfCiv()).getIsPlayer()) {
                  Menu_InGame_Tribute.updateVassalsSpendings(nCivA);
               }
            } catch (Exception var10) {
            }
         }

         for (int ix = 0; ix < core.getCiv(nCivB).getLoansSize(); ix++) {
            core.getCiv(nCivA).addLoanNew(core.getCiv(nCivB).getLoan(ix).iGoldPerTurn, core.getCiv(nCivB).getLoan(ix).iTurnsLeft);
         }

         core.getCiv(nCivB).clearLoans();

         for (int ix = core.getCiv(nCivB).getFestivalsSize() - 1; ix >= 0; ix--) {
            core.getCiv(nCivA).addFestival(core.getCiv(nCivB).getFestival(ix));
            core.getCiv(nCivB).removeFestival(ix);
         }

         for (int ix = core.getCiv(nCivB).getAssimilatesSize() - 1; ix >= 0; ix--) {
            core.getCiv(nCivA).addAssimilate(core.getCiv(nCivB).getAssimilate(ix));
            core.getCiv(nCivB).removeAssimilate(ix);
         }

         for (int ix = core.getCiv(nCivB).getInvestsSize() - 1; ix >= 0; ix--) {
            core.getCiv(nCivA).addInvest(core.getCiv(nCivB).getInvest(ix));
            core.getCiv(nCivB).removeInvest(ix);
         }

         if ((core.getPlayer(PLAYER_TURN_ID).getCivId() == nCivA || core.getPlayer(PLAYER_TURN_ID).getCivId() == nCivB) && FOG_OF_WAR > 0) {
            for (int ix = 0; ix < core.getProvinSize(); ix++) {
               core.getProv(ix).updateDrawArmyInProv();
            }
         }

         try {
            if (hreMgr.holyRomanEmpire.getIsEmperor(nCivB)) {
               hreMgr.holyRomanEmpire.setEmperor(nCivA);
            }
         } catch (Exception ex) {
            exceptionStack(ex);
         }

         gameAction.buildRank_Score(nCivA);
         gameAction.buildRank_Score(nCivB);
         gameAction.buildRank_Positions();
         if (core.getPlayer(PLAYER_TURN_ID).getCivId() == nCivA || core.getPlayer(PLAYER_TURN_ID).getCivId() == nCivB) {
            menus.updateInGameTopAll(core.getPlayer(PLAYER_TURN_ID).getCivId());
         }

         if (gameAction.getActiveTurnStateID() == GameAction.TurnStates.INPUT_ORDERS) {
            setActiveCivInfoId(getActiveCivInfoId());
         }

         if (gameAction.getActiveTurnStateID() == GameAction.TurnStates.INPUT_ORDERS) {
            core.getCiv(nCivA).loadFlag();
         } else {
            unionFlagsToGenerate_Manager.addFlagToLoad(nCivA);
         }

         if (generateFlag) {
            for (int ix = 0; ix < core.getPlayersSize(); ix++) {
               if (core.getPlayer(ix).getCivId() == nCivA || core.getPlayer(ix).getCivId() == nCivB) {
                  unionFlagsToGenerate_Manager.lFlags.add(new UnionFlagsToGenerate());
                  int tGenerateID = unionFlagsToGenerate_Manager.lFlags.size() - 1;
                  String[] tempD = core.getCiv(core.getPlayer(ix).getCivId()).getCivTag().split(";");

                  for (int j = 0; j < tempD.length; j++) {
                     unionFlagsToGenerate_Manager.lFlags.get(tGenerateID).lTags.add(tempD[j]);
                  }

                  unionFlagsToGenerate_Manager.lFlags.get(tGenerateID).typeOfAction = UnionFlagsToGenerate_TypesOfAction.PLAYER_ID;
                  unionFlagsToGenerate_Manager.lFlags.get(tGenerateID).iID = core.getPlayer(ix).getCivId();
               }
            }
         } else {
            for (int ix = 0; ix < core.getPlayersSize(); ix++) {
               if (core.getPlayer(ix).getCivId() == nCivA || core.getPlayer(ix).getCivId() == nCivB) {
                  Core.addSimpleTask(new Core.SimpleTask("loadPlayersFlag" + ix, ix) {
                     @Override
                     public void update() {
                        CFG.core.getPlayer(this.id).loadPlayersFlag();
                     }
                  });
               }
            }
         }

         try {
            if (hreMgr.getHRE().getEmperor() == nCivB) {
               hreMgr.getHRE().addPrince(nCivA);
               hreMgr.getHRE().setEmperor(nCivA);
            }
         } catch (Exception var8) {
         }

         historyManager.addHistoryLog(new HistoryLog_Union(nCivA));
      }
   }

   public static Object deserializeIgnoringUID(byte[] bytes) throws IOException, ClassNotFoundException {
      ByteArrayInputStream b = new ByteArrayInputStream(bytes);
      ObjectInputStream o = new ObjectInputStream(b) {
         @Override
         protected ObjectStreamClass readClassDescriptor() throws IOException, ClassNotFoundException {
            ObjectStreamClass incoming = super.readClassDescriptor();
            ObjectStreamClass local = ObjectStreamClass.lookup(Class.forName(incoming.getName()));
            return local != null && incoming.getSerialVersionUID() != local.getSerialVersionUID() ? local : incoming;
         }
      };
      return o.readObject();
   }

   public int getSecondsSinceAppActive() {
      sUM.sUI.getStatI("app_active", 0);
      return 0;
   }

   public static void exceptionStack(Throwable e) {
      if (LOGs) {
         e.printStackTrace();
         if (GameValues.gvLogs.SAVE_LOGS_TO_FILE) {
            try {
               StringWriter sw = new StringWriter();
               PrintWriter pw = new PrintWriter(sw);
               e.printStackTrace(pw);
               pw.flush();
               FileHandle file;
               if (FileManager.IS_MAC) {
                  file = Gdx.files.external("logsAoH2DE.txt");
               } else {
                  file = Gdx.files.local("logsAoH2DE.txt");
               }

               file.writeString("\n" + sw.toString(), append);
               append = true;
               if (appendNum++ > 999) {
                  append = false;
                  appendNum = 0;
               }
            } catch (Exception var4) {
            }
         }
      }
   }

   public static void LOG(String log) {
      LOG("DEFAULT", log);
      if (GameValues.gvLogs.SAVE_LOGS_TO_FILE) {
         FileHandle file;
         if (FileManager.IS_MAC) {
            file = Gdx.files.external("logsAoH2DE.txt");
         } else {
            file = Gdx.files.local("logsAoH2DE.txt");
         }

         file.writeString("\n" + log, append);
         append = true;
         if (appendNum++ > 999) {
            append = false;
            appendNum = 0;
         }
      }
   }

   public static void LOG(String log, String log2) {
      if (LOGs) {
         Gdx.app.log(log, log2);
         if (GameValues.gvLogs.SAVE_LOGS_TO_FILE) {
            FileHandle file;
            if (FileManager.IS_MAC) {
               file = Gdx.files.external("logsAoH2DE.txt");
            } else {
               file = Gdx.files.local("logsAoH2DE.txt");
            }

            file.writeString("\n[" + log + "] ", append);
            append = true;
            file.writeString(log2, true);
            if (appendNum++ > 999) {
               append = false;
               appendNum = 0;
            }
         }
      }
   }

   public static void LOG(Throwable e) {
      if (LOGs) {
         e.printStackTrace();
         if (GameValues.gvLogs.SAVE_LOGS_TO_FILE) {
            FileHandle file;
            if (FileManager.IS_MAC) {
               file = Gdx.files.external("logsAoH2DE.txt");
            } else {
               file = Gdx.files.local("logsAoH2DE.txt");
            }

            StringWriter sw = new StringWriter();
            PrintWriter pw = new PrintWriter(sw);
            e.printStackTrace(pw);
            file.writeString(sw.toString(), append);
            append = true;
            if (appendNum++ > 999) {
               append = false;
               appendNum = 0;
            }
         }
      }
   }

   public int getImageWidth(int image) {
      return sUM.sUT.getImageWidth(image);
   }

   public int getImageHeight(int image) {
      return sUM.sUT.getImageHeight(image);
   }

   public static void loadRandomProvinceNames() {
      try {
         FileHandle tempFileT = FileManager.loadFile("game/random/RandomProvinceNames.txt");
         String[] tempSplit = tempFileT.readString().split("\n");

         for (int i = 0; i < tempSplit.length; i++) {
            randomProvinceNames.add(tempSplit[i]);
         }
      } catch (Exception ex) {
         exceptionStack(ex);
      }
   }

   public static final void investAllDevelopment() {
      int num3 = core.investDevAllProvinces(core.getPlayer(PLAYER_TURN_ID).getCivId());
      if (num3 > 0) {
         menus.rebuildMenu_InGame_Infobox_AllAction(lang.get("Invest"), lang.get("Provinces") + ": " + num3, Images.infoDev);
      } else {
         toastM.addM(lang.get("Invest") + ": " + lang.get("Provinces") + ": " + num3, COLOR_TEXT_NUM_OF_PROVINCES);
         toastM.setTimeInView(2500);
      }

      menus.updateInGameTopAll(core.getPlayer(PLAYER_TURN_ID).getCivId());
      if (num3 > 0) {
         gameAction.updateInGame_ProvinceInfo();
         if (menus.getInGame_ProvincemMore_Visible()) {
            menus.setVisible_InGame_ProvinceMore(true, true);
         }

         if (mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_DEVELOPMENT_MODE && menus.getVisible_InGame_View_Stats()) {
            menus.setVisible_InGame_ViewDevelopment(true);
         }

         SFXManager.playSound(age.of.civilizations2.jakowski.lukasz.SFXManager.SFX_WORKSHOP);
      }
   }

   public static Color getColorMixed_2(Color colorVassal, Color colorLord) {
      return new Color(
         colorLord.r * GameValues.gvVassal.VASSAL_COLOR_LORD_PERC + colorVassal.r * GameValues.gvVassal.VASSAL_COLOR_VASSAL_PERC,
         colorLord.g * GameValues.gvVassal.VASSAL_COLOR_LORD_PERC + colorVassal.g * GameValues.gvVassal.VASSAL_COLOR_VASSAL_PERC,
         colorLord.b * GameValues.gvVassal.VASSAL_COLOR_LORD_PERC + colorVassal.b * GameValues.gvVassal.VASSAL_COLOR_VASSAL_PERC,
         colorVassal.a
      );
   }

   public static Color getColorMixed_3(Color colorVassal, Color colorLord) {
      return new Color(
         colorLord.r * 0.4F + colorVassal.r * 0.6F, colorLord.g * 0.4F + colorVassal.g * 0.6F, colorLord.b * 0.4F + colorVassal.b * 0.6F, colorVassal.a
      );
   }

   public static void investAllEconomy() {
      int num2 = core.investEconomyAllProvinces(core.getPlayer(PLAYER_TURN_ID).getCivId());
      if (num2 > 0) {
         menus.rebuildMenu_InGame_Infobox_AllAction(lang.get("Invest"), lang.get("Provinces") + ": " + num2, Images.infoEconomy);
      } else {
         toastM.addM(lang.get("Invest") + ": " + lang.get("Provinces") + ": " + num2, COLOR_TEXT_NUM_OF_PROVINCES);
         toastM.setTimeInView(2500);
      }

      menus.updateInGameTopAll(core.getPlayer(PLAYER_TURN_ID).getCivId());
      if (num2 > 0) {
         gameAction.updateInGame_ProvinceInfo();
         if (menus.getInGame_ProvincemMore_Visible()) {
            menus.setVisible_InGame_ProvinceMore(true, true);
         }

         if (mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_ECONOMY_MODE && menus.getVisible_InGame_View_Stats()) {
            menus.setVisible_InGame_ViewEconomy(true);
         }

         SFXManager.playSound(age.of.civilizations2.jakowski.lukasz.SFXManager.SFX_WORKSHOP);
      }
   }

   public static void festivalAll() {
      int num4 = core.festivalAllProvinces(core.getPlayer(PLAYER_TURN_ID).getCivId());
      if (num4 > 0) {
         menus.rebuildMenu_InGame_Infobox_AllAction(lang.get("Festival"), lang.get("Provinces") + ": " + num4, Images.infoFestival);
      } else {
         toastM.addM(lang.get("Festival") + ": " + lang.get("Provinces") + ": " + num4, COLOR_TEXT_NUM_OF_PROVINCES);
         toastM.setTimeInView(2500);
      }

      menus.updateInGameTopAll(core.getPlayer(PLAYER_TURN_ID).getCivId());
      if (num4 > 0) {
         gameAction.updateInGame_ProvinceInfo();
         if (menus.getInGame_ProvincemMore_Visible()) {
            menus.setVisible_InGame_ProvinceMore(true, true);
         }

         if (mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_HAPPINESS_MODE && menus.getVisible_InGame_View_Stats()) {
            menus.setVisible_InGame_ViewHappiness(true);
         }
      }
   }

   public static void assimilateAll() {
      int num = core.assimilateAllProvinces(core.getPlayer(PLAYER_TURN_ID).getCivId());
      if (num > 0) {
         menus.rebuildMenu_InGame_Infobox_AllAction(lang.get("Assimilate"), lang.get("Provinces") + ": " + num, Images.infoStability);
      } else {
         toastM.addM(lang.get("Assimilate") + ": " + lang.get("Provinces") + ": " + num, COLOR_TEXT_NUM_OF_PROVINCES);
         toastM.setTimeInView(2500);
      }

      menus.updateInGameTopAll(core.getPlayer(PLAYER_TURN_ID).getCivId());
      if (num > 0) {
         gameAction.updateInGame_ProvinceInfo();
         if (menus.getInGame_ProvincemMore_Visible()) {
            menus.setVisible_InGame_ProvinceMore(true, true);
         }

         if (mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_PROVINCE_STABILITY_MODE && menus.getVisible_InGame_View_Stats()) {
            menus.setVisible_InGame_ViewProvinceStability(true);
         }

         SFXManager.playSound(age.of.civilizations2.jakowski.lukasz.SFXManager.SFX_ASSIMILATE);
      }
   }

   public static final int getCivilizationRanking_IMG_STAR_CIVID(int iCivID) {
      try {
         if (core.getCiv(iCivID).getRankPos() <= numGold) {
            return Images.rank;
         }

         if (core.getCiv(iCivID).getRankPos() <= numSilver) {
            return Images.rank1;
         }

         if (core.getCiv(iCivID).getRankPos() <= numBronze) {
            return Images.rank2;
         }
      } catch (Exception var2) {
      }

      return Images.rank3;
   }

   public static final void drawRectInfoBox_Left_Title(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, int nHeight) {
      oSB.setColor(new Color(COLOR_GRADIENT_DARK_BLUE.r, COLOR_GRADIENT_DARK_BLUE.g, COLOR_GRADIENT_DARK_BLUE.b, 0.35F));
      IMGManager.getIMG(Images.pix255).draw2O(oSB, nPosX, nPosY - IMGManager.getIMG(Images.pix255).getHeight(), nWidth, nHeight);
      oSB.setColor(new Color(COLOR_BOX_GRADIENT.r, COLOR_BOX_GRADIENT.g, COLOR_BOX_GRADIENT.b, 0.525F));
      IMGManager.getIMG(Images.sliderGradient)
         .drawO(oSB, nPosX, nPosY - IMGManager.getIMG(Images.sliderGradient).getHeight(), nWidth / 2, nHeight, false, false);
      oSB.setColor(new Color(COLOR_BOX_GRADIENT.r, COLOR_BOX_GRADIENT.g, COLOR_BOX_GRADIENT.b, 0.525F));
      IMGManager.getIMG(Images.sliderGradient)
         .drawO(oSB, nPosX + nWidth - nWidth / 2, nPosY - IMGManager.getIMG(Images.sliderGradient).getHeight(), nWidth / 2, nHeight, true, false);
      oSB.setColor(0.0F, 0.0F, 0.0F, 0.45F);
      IMGManager.getIMG(Images.gradient).drawO(oSB, nPosX, nPosY - IMGManager.getIMG(Images.gradient).getHeight(), nWidth, nHeight / 5);
      oSB.setColor(0.0F, 0.0F, 0.0F, 0.375F);
      IMGManager.getIMG(Images.gradient)
         .drawO(oSB, nPosX, nPosY + nHeight - nHeight / 5 - IMGManager.getIMG(Images.gradient).getHeight(), nWidth, nHeight / 5, false, true);
      oSB.setColor(COLOR_NEW_GAME_EDGE_LINE2);
      IMGManager.getIMG(Images.pix255).drawO(oSB, nPosX, nPosY - IMGManager.getIMG(Images.pix255).getHeight(), nWidth, 1, true, false);
      IMGManager.getIMG(Images.pix255).drawO(oSB, nPosX, nPosY + nHeight - 1 - IMGManager.getIMG(Images.pix255).getHeight(), nWidth, 1, true, false);
      oSB.setColor(0.0F, 0.0F, 0.0F, 0.55F);
      IMGManager.getIMG(Images.pix255).drawO(oSB, nPosX, nPosY - IMGManager.getIMG(Images.pix255).getHeight() + 1, nWidth, 1, true, false);
      IMGManager.getIMG(Images.pix255).drawO(oSB, nPosX, nPosY + nHeight - 2 - IMGManager.getIMG(Images.pix255).getHeight(), nWidth, 1, true, false);
      oSB.setColor(Color.WHITE);
   }

   public static final void drawRect_InfoBox_Left(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, int nHeight) {
      oSB.setColor(new Color(COLOR_GRADIENT_DARK_BLUE.r, COLOR_GRADIENT_DARK_BLUE.g, COLOR_GRADIENT_DARK_BLUE.b, 0.35F));
      IMGManager.getIMG(Images.pix255).draw2O(oSB, nPosX, nPosY - IMGManager.getIMG(Images.pix255).getHeight(), nWidth, nHeight);
      oSB.setColor(new Color(COLOR_BOX_GRADIENT.r, COLOR_BOX_GRADIENT.g, COLOR_BOX_GRADIENT.b, 0.375F));
      IMGManager.getIMG(Images.sliderGradient)
         .drawO(oSB, nPosX, nPosY - IMGManager.getIMG(Images.sliderGradient).getHeight(), nWidth / 2, nHeight, false, false);
      oSB.setColor(new Color(COLOR_BOX_GRADIENT.r, COLOR_BOX_GRADIENT.g, COLOR_BOX_GRADIENT.b, 0.475F));
      IMGManager.getIMG(Images.sliderGradient)
         .drawO(oSB, nPosX + nWidth - nWidth / 2, nPosY - IMGManager.getIMG(Images.sliderGradient).getHeight(), nWidth / 2, nHeight, true, false);
      oSB.setColor(0.0F, 0.0F, 0.0F, 0.45F);
      IMGManager.getIMG(Images.gradient).drawO(oSB, nPosX, nPosY - IMGManager.getIMG(Images.gradient).getHeight(), nWidth, nHeight / 5);
      oSB.setColor(0.0F, 0.0F, 0.0F, 0.375F);
      IMGManager.getIMG(Images.gradient)
         .drawO(oSB, nPosX, nPosY + nHeight - nHeight / 5 - IMGManager.getIMG(Images.gradient).getHeight(), nWidth, nHeight / 5, false, true);
      oSB.setColor(new Color(COLOR_FLAG_FRAME.r, COLOR_FLAG_FRAME.g, COLOR_FLAG_FRAME.b, 0.475F));
      IMGManager.getIMG(Images.sliderGradient).drawO(oSB, nPosX, nPosY - IMGManager.getIMG(Images.sliderGradient).getHeight(), nWidth, 1);
      IMGManager.getIMG(Images.sliderGradient).drawO(oSB, nPosX, nPosY + nHeight - 1 - IMGManager.getIMG(Images.sliderGradient).getHeight(), nWidth, 1);
      IMGManager.getIMG(Images.pix255).drawO(oSB, nPosX, nPosY + 1 - IMGManager.getIMG(Images.pix255).getHeight(), 1, nHeight - 2);
      oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.175F));
      drawRect(oSB, nPosX - 1, nPosY - 2, nWidth + 1, nHeight + 2);
      oSB.setColor(Color.WHITE);
   }

   public static final void drawRect_InfoBox_Right(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, int nHeight) {
      oSB.setColor(new Color(COLOR_GRADIENT_DARK_BLUE.r, COLOR_GRADIENT_DARK_BLUE.g, COLOR_GRADIENT_DARK_BLUE.b, 0.35F));
      IMGManager.getIMG(Images.pix255).draw2O(oSB, nPosX, nPosY - IMGManager.getIMG(Images.pix255).getHeight(), nWidth, nHeight);
      oSB.setColor(new Color(COLOR_BOX_GRADIENT.r, COLOR_BOX_GRADIENT.g, COLOR_BOX_GRADIENT.b, 0.475F));
      IMGManager.getIMG(Images.sliderGradient)
         .drawO(oSB, nPosX, nPosY - IMGManager.getIMG(Images.sliderGradient).getHeight(), nWidth / 2, nHeight, false, false);
      oSB.setColor(new Color(COLOR_BOX_GRADIENT.r, COLOR_BOX_GRADIENT.g, COLOR_BOX_GRADIENT.b, 0.375F));
      IMGManager.getIMG(Images.sliderGradient)
         .drawO(oSB, nPosX + nWidth - nWidth / 2, nPosY - IMGManager.getIMG(Images.sliderGradient).getHeight(), nWidth / 2, nHeight, true, false);
      oSB.setColor(0.0F, 0.0F, 0.0F, 0.45F);
      IMGManager.getIMG(Images.gradient).drawO(oSB, nPosX, nPosY - IMGManager.getIMG(Images.gradient).getHeight(), nWidth, nHeight / 5);
      oSB.setColor(0.0F, 0.0F, 0.0F, 0.375F);
      IMGManager.getIMG(Images.gradient)
         .drawO(oSB, nPosX, nPosY + nHeight - nHeight / 5 - IMGManager.getIMG(Images.gradient).getHeight(), nWidth, nHeight / 5, false, true);
      oSB.setColor(new Color(COLOR_FLAG_FRAME.r, COLOR_FLAG_FRAME.g, COLOR_FLAG_FRAME.b, 0.475F));
      IMGManager.getIMG(Images.sliderGradient).drawO(oSB, nPosX, nPosY - IMGManager.getIMG(Images.sliderGradient).getHeight(), nWidth, 1, true, false);
      IMGManager.getIMG(Images.sliderGradient)
         .drawO(oSB, nPosX, nPosY + nHeight - 1 - IMGManager.getIMG(Images.sliderGradient).getHeight(), nWidth, 1, true, false);
      IMGManager.getIMG(Images.pix255).drawO(oSB, nPosX + nWidth - 1, nPosY + 1 - IMGManager.getIMG(Images.pix255).getHeight(), 1, nHeight - 2);
      oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.175F));
      drawRect(oSB, nPosX - 1, nPosY - 2, nWidth + 1, nHeight + 2);
      oSB.setColor(Color.WHITE);
   }

   public static final void drawRect_NewGameBoxDefault(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, int nHeight) {
      IMGManager.getIMG(Images.gameBox)
         .draw2O(
            oSB,
            nPosX,
            nPosY - IMGManager.getIMG(Images.gameBox).getHeight(),
            nWidth - IMGManager.getIMG(Images.gameBox).getWidth(),
            nHeight - IMGManager.getIMG(Images.gameBox).getHeight()
         );
      IMGManager.getIMG(Images.gameBox)
         .draw2O(
            oSB,
            nPosX + nWidth - IMGManager.getIMG(Images.gameBox).getWidth(),
            nPosY - IMGManager.getIMG(Images.gameBox).getHeight(),
            IMGManager.getIMG(Images.gameBox).getWidth(),
            nHeight - IMGManager.getIMG(Images.gameBox).getHeight(),
            true
         );
      IMGManager.getIMG(Images.gameBox)
         .draw2O(
            oSB,
            nPosX,
            nPosY + nHeight - IMGManager.getIMG(Images.gameBox).getHeight() - IMGManager.getIMG(Images.gameBox).getHeight(),
            nWidth - IMGManager.getIMG(Images.gameBox).getWidth(),
            IMGManager.getIMG(Images.gameBox).getHeight(),
            false,
            true
         );
      IMGManager.getIMG(Images.gameBox)
         .drawO(oSB, nPosX + nWidth - IMGManager.getIMG(Images.gameBox).getWidth(), nPosY + nHeight - IMGManager.getIMG(Images.gameBox).getHeight(), true, true);
   }

   public static final void drawRect_NewGameBoxEDGE(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, int nHeight) {
      IMGManager.getIMG(Images.gameTopEdge)
         .draw2O(
            oSB,
            nPosX,
            nPosY - IMGManager.getIMG(Images.gameTopEdge).getHeight(),
            nWidth - IMGManager.getIMG(Images.gameTopEdge).getWidth(),
            nHeight - IMGManager.getIMG(Images.gameTopEdge).getHeight()
         );
      IMGManager.getIMG(Images.gameTopEdge)
         .draw2O(
            oSB,
            nPosX + nWidth - IMGManager.getIMG(Images.gameTopEdge).getWidth(),
            nPosY - IMGManager.getIMG(Images.gameTopEdge).getHeight(),
            IMGManager.getIMG(Images.gameTopEdge).getWidth(),
            nHeight - IMGManager.getIMG(Images.gameTopEdge).getHeight(),
            true,
            false
         );
      IMGManager.getIMG(Images.gameTopEdge)
         .draw2O(
            oSB,
            nPosX,
            nPosY + nHeight - IMGManager.getIMG(Images.gameTopEdge).getHeight() * 2,
            nWidth - IMGManager.getIMG(Images.gameTopEdge).getWidth(),
            IMGManager.getIMG(Images.gameTopEdge).getHeight(),
            false,
            true
         );
      IMGManager.getIMG(Images.gameTopEdge)
         .draw2O(
            oSB,
            nPosX + nWidth - IMGManager.getIMG(Images.gameTopEdge).getWidth(),
            nPosY + nHeight - IMGManager.getIMG(Images.gameTopEdge).getHeight() * 2,
            IMGManager.getIMG(Images.gameTopEdge).getWidth(),
            IMGManager.getIMG(Images.gameTopEdge).getHeight(),
            true,
            true
         );
   }

   public static final void drawEditorTitle_EdgeR(SpriteBatch oSB, int nPosX, int nPosY, int iWidth, int iHeight) {
      IMGManager.getIMG(Images.editor_top).draw2O(oSB, nPosX, nPosY - IMGManager.getIMG(Images.editor_top).getHeight(), iWidth, iHeight + 1, true, true);
      oSB.setColor(new Color(0.025F, 0.03F, 0.092F, 0.225F));
      IMGManager.getIMG(Images.line32Off1).drawO(oSB, nPosX, nPosY - IMGManager.getIMG(Images.line32Off1).getHeight(), iWidth, iHeight - 2);
      oSB.setColor(new Color(COLOR_FLAG_FRAME.r, COLOR_FLAG_FRAME.g, COLOR_FLAG_FRAME.b, 0.75F));
      IMGManager.getIMG(Images.line32Off1).drawO(oSB, nPosX, nPosY + iHeight - 1 - IMGManager.getIMG(Images.line32Off1).getHeight(), iWidth, 1);
      oSB.setColor(Color.WHITE);
   }

   public static final void drawEditorTitle_Edge_R_Reflected(SpriteBatch oSB, int nPosX, int nPosY, int iWidth, int iHeight) {
      IMGManager.getIMG(Images.editor_top).draw2O(oSB, nPosX, nPosY - IMGManager.getIMG(Images.editor_top).getHeight(), iWidth, iHeight + 1, false, true);
      oSB.setColor(new Color(0.025F, 0.03F, 0.092F, 0.225F));
      IMGManager.getIMG(Images.line32Off1).drawO(oSB, nPosX, nPosY - IMGManager.getIMG(Images.line32Off1).getHeight(), iWidth, iHeight - 2);
      oSB.setColor(new Color(COLOR_FLAG_FRAME.r, COLOR_FLAG_FRAME.g, COLOR_FLAG_FRAME.b, 0.75F));
      IMGManager.getIMG(Images.line32Off1).drawO(oSB, nPosX, nPosY + iHeight - 1 - IMGManager.getIMG(Images.line32Off1).getHeight(), iWidth, 1);
      oSB.setColor(Color.WHITE);
   }

   public static final void drawEditorTitle_Edge_LR(SpriteBatch oSB, int nPosX, int nPosY, int iWidth, int iHeight) {
      IMGManager.getIMG(Images.editor_top)
         .draw2O(
            oSB, nPosX, nPosY - IMGManager.getIMG(Images.editor_top).getHeight(), IMGManager.getIMG(Images.editor_top).getWidth(), iHeight + 1, false, true
         );
      IMGManager.getIMG(Images.editor_top)
         .draw2O(
            oSB,
            nPosX + IMGManager.getIMG(Images.editor_top).getWidth(),
            nPosY - IMGManager.getIMG(Images.editor_top).getHeight(),
            iWidth - IMGManager.getIMG(Images.editor_top).getWidth(),
            iHeight + 1,
            true,
            true
         );
      oSB.setColor(new Color(0.025F, 0.03F, 0.092F, 0.225F));
      IMGManager.getIMG(Images.line32Off1).drawO(oSB, nPosX, nPosY - IMGManager.getIMG(Images.line32Off1).getHeight(), iWidth, iHeight - 2);
      oSB.setColor(new Color(COLOR_FLAG_FRAME.r, COLOR_FLAG_FRAME.g, COLOR_FLAG_FRAME.b, 0.75F));
      IMGManager.getIMG(Images.line32Off1).drawO(oSB, nPosX, nPosY + iHeight - 1 - IMGManager.getIMG(Images.line32Off1).getHeight(), iWidth, 1);
      oSB.setColor(Color.WHITE);
   }

   public static final void drawEditorTitle_Bot_Edge_LR(SpriteBatch oSB, int nPosX, int nPosY, int iWidth, int iHeight) {
      IMGManager.getIMG(Images.editor_top)
         .draw2O(
            oSB, nPosX, nPosY - IMGManager.getIMG(Images.editor_top).getHeight(), IMGManager.getIMG(Images.editor_top).getWidth(), iHeight + 1, false, false
         );
      IMGManager.getIMG(Images.editor_top)
         .draw2O(
            oSB,
            nPosX + IMGManager.getIMG(Images.editor_top).getWidth(),
            nPosY - IMGManager.getIMG(Images.editor_top).getHeight(),
            iWidth - IMGManager.getIMG(Images.editor_top).getWidth(),
            iHeight + 1,
            true,
            false
         );
      oSB.setColor(new Color(0.025F, 0.03F, 0.092F, 0.225F));
      IMGManager.getIMG(Images.line32Off1).drawO(oSB, nPosX, nPosY - IMGManager.getIMG(Images.line32Off1).getHeight() + 2, iWidth, iHeight - 2);
      oSB.setColor(new Color(COLOR_FLAG_FRAME.r, COLOR_FLAG_FRAME.g, COLOR_FLAG_FRAME.b, 0.75F));
      IMGManager.getIMG(Images.line32Off1).drawO(oSB, nPosX, nPosY + iHeight - 1 - IMGManager.getIMG(Images.line32Off1).getHeight(), iWidth, 1);
      oSB.setColor(Color.WHITE);
   }

   public static final void drawEditorButtons_Bot_Edge_R(SpriteBatch oSB, int nPosX, int nPosY, int iWidth, int iHeight) {
      IMGManager.getIMG(Images.editor_top).draw2O(oSB, nPosX, nPosY - 1 - IMGManager.getIMG(Images.editor_top).getHeight(), iWidth, iHeight + 1, true, false);
      IMGManager.getIMG(Images.editor_top_line)
         .draw2O(oSB, nPosX + iWidth - 1, nPosY - 2, IMGManager.getIMG(Images.editor_top_line).getWidth(), iHeight + 1, false, true);
      oSB.setColor(new Color(COLOR_FLAG_FRAME.r, COLOR_FLAG_FRAME.g, COLOR_FLAG_FRAME.b, 0.75F));
      IMGManager.getIMG(Images.sliderGradient).drawO(oSB, nPosX, nPosY - IMGManager.getIMG(Images.sliderGradient).getHeight(), iWidth - PADD, 1);
      oSB.setColor(Color.WHITE);
   }

   public static final void drawEditorButtons_Bot_Edge_R_Reflected(SpriteBatch oSB, int nPosX, int nPosY, int iWidth, int iHeight) {
      IMGManager.getIMG(Images.editor_top).draw2O(oSB, nPosX, nPosY - 1 - IMGManager.getIMG(Images.editor_top).getHeight(), iWidth, iHeight + 1, false, false);
      IMGManager.getIMG(Images.editor_top_line)
         .draw2O(oSB, nPosX - 1, nPosY - 2, IMGManager.getIMG(Images.editor_top_line).getWidth(), iHeight + 1, true, true);
      oSB.setColor(new Color(COLOR_FLAG_FRAME.r, COLOR_FLAG_FRAME.g, COLOR_FLAG_FRAME.b, 0.75F));
      IMGManager.getIMG(Images.sliderGradient)
         .drawO(oSB, nPosX + PADD, nPosY - IMGManager.getIMG(Images.sliderGradient).getHeight(), iWidth - PADD, 1, true, false);
      oSB.setColor(Color.WHITE);
   }

   public static final void drawEditorButtons_Top_Edge_R(SpriteBatch oSB, int nPosX, int nPosY, int iWidth, int iHeight) {
      IMGManager.getIMG(Images.editor_top).draw2O(oSB, nPosX, nPosY - IMGManager.getIMG(Images.editor_top).getHeight(), iWidth, iHeight + 1, true, true);
      IMGManager.getIMG(Images.editor_top_line)
         .draw2O(
            oSB,
            nPosX + iWidth - 1,
            nPosY - IMGManager.getIMG(Images.editor_top_line).getHeight(),
            IMGManager.getIMG(Images.editor_top_line).getWidth(),
            iHeight + 1,
            false,
            true
         );
   }

   public static final void drawEditorButtons_Top_Edge_R_Reflected(SpriteBatch oSB, int nPosX, int nPosY, int iWidth, int iHeight) {
      IMGManager.getIMG(Images.editor_top).draw2O(oSB, nPosX, nPosY - IMGManager.getIMG(Images.editor_top).getHeight(), iWidth, iHeight + 1, false, true);
      IMGManager.getIMG(Images.editor_top_line)
         .draw2O(
            oSB,
            nPosX - 1,
            nPosY - IMGManager.getIMG(Images.editor_top_line).getHeight(),
            IMGManager.getIMG(Images.editor_top_line).getWidth(),
            iHeight + 1,
            true,
            true
         );
   }

   public static final void drawBG_WithGradient(SpriteBatch oSB, int nPosX, int nPosY, int iWidth, int iHeight) {
      oSB.setColor(new Color(0.0F, 0.01F, 0.012F, 0.45F));
      IMGManager.getIMG(Images.pix255).draw2O(oSB, nPosX, nPosY - IMGManager.getIMG(Images.pix255).getHeight(), iWidth, iHeight);
      oSB.setColor(new Color(0.0F, 0.01F, 0.012F, 0.32F));
      IMGManager.getIMG(Images.patternReversed).draw2O(oSB, nPosX, nPosY - IMGManager.getIMG(Images.patternReversed).getHeight(), iWidth, iHeight);
      oSB.setColor(new Color(0.0F, 0.01F, 0.012F, 0.75F));
      IMGManager.getIMG(Images.gradient).drawO(oSB, nPosX, nPosY - IMGManager.getIMG(Images.gradient).getHeight(), iWidth, iHeight / 4);
      IMGManager.getIMG(Images.gradient)
         .drawO(oSB, nPosX, nPosY - IMGManager.getIMG(Images.gradient).getHeight() + iHeight - iHeight / 4, iWidth, iHeight, false, true);
      oSB.setColor(COLOR_CREATE_NEW_GAME_BOX_PLAYERS);
      IMGManager.getIMG(Images.pix255).draw2O(oSB, nPosX, nPosY - IMGManager.getIMG(Images.pix255).getHeight(), iWidth, 1);
      IMGManager.getIMG(Images.pix255).draw2O(oSB, nPosX, nPosY + iHeight - 1 - IMGManager.getIMG(Images.pix255).getHeight(), iWidth, 1);
      oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.6F));
      IMGManager.getIMG(Images.pix255).draw2O(oSB, nPosX, nPosY - IMGManager.getIMG(Images.pix255).getHeight() - 1, iWidth, 1);
      IMGManager.getIMG(Images.pix255).draw2O(oSB, nPosX, nPosY + iHeight - 1 - IMGManager.getIMG(Images.pix255).getHeight() + 1, iWidth, 1);
      oSB.setColor(Color.WHITE);
   }

   public boolean isOverlayEnabled() {
      sUM.sUI.requestCurrentStats();
      return false;
   }

   public static final void setDialogType(DialogType nDialogType) {
      dialogType = nDialogType;
      menus.getDialogMenu().getMenuElem(1).setClickable(true);
      menus.getDialogMenu().getMenuElem(2).setClickable(true);

      try {
         switch (dialogType) {
            case EXIT_GAME:
               menus.getDialogMenu().getMenuElem(3).setTextE(lang.get("ExitTheGame"));
               break;
            case SELECT_CIVILIZATION:
               menus.getDialogMenu()
                  .getMenuElem(3)
                  .setTextE(lang.get("PlayAs") + " " + core.getCiv(core.getProv(core.getActiveProvID()).getCivId()).getCivName() + "?");
               break;
            case PAUSE_GAME:
               menus.getDialogMenu().getMenuElem(3).setTextE(lang.get("AreYouSure") + " " + lang.get("ExitToMainMenu") + "?");
               break;
            case CREATE_RANDOM_GAME_EXIT_MAIN_MENU:
               menus.getDialogMenu().getMenuElem(3).setTextE(lang.get("AreYouSure") + " " + lang.get("ExitToMainMenu") + "?");
               break;
            case PEACE_TREATY_BACK_ARE_YOU_SURE:
               menus.getDialogMenu().getMenuElem(3).setTextE(lang.get("Back") + "? " + lang.get("AreYouSure"));
               break;
            case SEND_DEMANDS:
               menus.getDialogMenu().getMenuElem(3).setTextE(lang.get("SendDemands") + "?");
               break;
            case PEACE_TREARY_ACCEPT:
               menus.getDialogMenu().getMenuElem(3).setTextE(lang.get("AcceptOffer") + "?");
               break;
            case PEACE_TREARY_REFUSE:
               menus.getDialogMenu().getMenuElem(3).setTextE(lang.get("Refuse") + "?");
               break;
            case ABADON:
               menus.getDialogMenu()
                  .getMenuElem(3)
                  .setTextE(lang.get("AbandonProvince") + "? " + core.getProv(Menu_InGame_AbandonProvince.iProvinceID).getName());
               break;
            case LEAVE_HRE:
               menus.getDialogMenu().getMenuElem(3).setTextE(lang.get("LeaveAlliance") + ": " + lang.get("HolyRomanEmpire") + "?");
               break;
            case DISSOLVE_HRE:
               menus.getDialogMenu().getMenuElem(3).setTextE(lang.get("DisolveAlliance") + ": " + lang.get("HolyRomanEmpire") + "?");
               break;
            case UNITE_HRE:
               menus.getDialogMenu().getMenuElem(3).setTextE(lang.get("UniteTheAlliance") + ": " + lang.get("HolyRomanEmpire") + "?");
               break;
            case INVITE_TO_HRE:
               menus.getDialogMenu()
                  .getMenuElem(3)
                  .setTextE(lang.get("InviteCivilization") + ": " + lang.get("HolyRomanEmpire") + "? " + core.getCiv(getActiveCivInfoId()).getCivName());
               break;
            case JOIN_A_WAR_AGGRESSORS:
               menus.getDialogMenu()
                  .getMenuElem(3)
                  .setTextE(lang.get("JoinAWar") + "? " + core.getCiv(core.getWar(Menu_InGame_WarDetails.WAR_ID).getAggressorID(0).getCivID()).getCivName());
               break;
            case JOIN_A_WAR_DEFENDERS:
               menus.getDialogMenu()
                  .getMenuElem(3)
                  .setTextE(lang.get("JoinAWar") + "? " + core.getCiv(core.getWar(Menu_InGame_WarDetails.WAR_ID).getDefenderID(0).getCivID()).getCivName());
               break;
            case COLONIZE_PROVINCE:
               menus.getDialogMenu().getMenuElem(3).setTextE(lang.get("Colonize") + "?");
               break;
            case END_GAME_SPECTACTOR:
               menus.getDialogMenu().getMenuElem(3).setTextE(lang.get("SpectatorMode") + "?");
               break;
            case END_GAME_EXIT_MAIN_MENU:
               menus.getDialogMenu().getMenuElem(3).setTextE(lang.get("ExitToMainMenu") + "?");
               break;
            case END_GAME_ONE_MORE_TURN:
               menus.getDialogMenu().getMenuElem(3).setTextE(lang.get("JustOneMoreTurnIPromise") + "?");
               break;
            case CONTINUE_AFTER_END_GAME:
               menus.getDialogMenu().getMenuElem(3).setTextE(lang.get("Back") + "?");
               break;
            case FIGHT_COALITION:
               menus.getDialogMenu().getMenuElem(3).setTextE(lang.get("FightTheCoalition") + "? " + lang.get("DeclareWar") + "?");
               break;
            case EXIT_CREATOR:
               menus.getDialogMenu().getMenuElem(3).setTextE(lang.get("ExitScenarioEditor") + "?");
               break;
            case PEACE_TREATY_TAKE_ALL:
               menus.getDialogMenu()
                  .getMenuElem(3)
                  .setTextE(core.getCiv(MANAGE_DIPLOMACY_CUSTOMIZE_ALLIANCE_ID).getCivName() + ". " + lang.get("TakeAll") + "?");
               break;
            case CREATE_SCENARIO_REMOVE_CIVILIZATION:
               menus.getDialogMenu()
                  .getMenuElem(3)
                  .setTextE(lang.get("Remove") + " " + core.getCiv(core.getProv(iCreateScenario_ActiveProvinceID).getCivId()).getCivName() + "?");
               break;
            case CREATE_SCENARIO_ASSIGN_CIVILIZATION:
               menus.getDialogMenu()
                  .getMenuElem(3)
                  .setTextE(lang.get("Select") + " " + core.getCiv(core.getProv(core.getActiveProvID()).getCivId()).getCivName() + "?");
               break;
            case TRADE_REQUEST_SELECT_CIV:
               menus.getDialogMenu()
                  .getMenuElem(3)
                  .setTextE(lang.get("Select") + " " + core.getCiv(core.getProv(core.getActiveProvID()).getCivId()).getCivName() + "?");
               break;
            case SAVE_SCENARIO:
               menus.getDialogMenu().getMenuElem(3).setTextE(lang.get("SaveScenario") + "?");
               break;
            case CREATE_SCENARIO_REMOVE_EVENT:
               menus.getDialogMenu()
                  .getMenuElem(3)
                  .setTextE(lang.get("Remove") + "? " + eventsManager.getEvent(eventsManager.createEvent_EditEventID).getEventName() + "?");
               break;
            case CONFIRM_LANGUAGE:
               menus.getDialogMenu().getMenuElem(3).setTextE(lang.get("Language") + ": " + lang.get("LANGUAGENAME") + "?");
               break;
            case CREATE_SCENARIO_EVENTS_EDIT_BACK:
               menus.getDialogMenu().getMenuElem(3).setTextE(lang.get("Back") + "?");
               break;
            case CREATE_SCENARIO_EVENTS_EDIT_SAVE:
               menus.getDialogMenu().getMenuElem(3).setTextE(lang.get("SaveEvent") + "?");
               break;
            case SURRENDER:
               menus.getDialogMenu()
                  .getMenuElem(3)
                  .setTextE(lang.get("Surrender") + "? " + core.getCiv(core.getPlayer(PLAYER_TURN_ID).getCivId()).getCivName());
               break;
            case FORM_A_CIV:
               menus.getDialogMenu().getMenuElem(3).setTextE(lang.get("FormX", lang.getCiv(formableCivs_GameData.getFormableCivTag())) + "?");
               break;
            case DESELET_ALL_SELECTED_PROVINCES:
            case DESELET_ALL_SELECTED_PROVINCES_CREATE_A_VASSAL:
            case DESELET_ALL_SELECTED_PROVINCES_CREATE_HOLY_ROMAN_EMPIRE:
               menus.getDialogMenu().getMenuElem(3).setTextE(lang.get("DeselectAll") + "?");
               break;
            case NO_ORDERS:
               menus.getDialogMenu().getMenuElem(3).setTextE(lang.get("NoOrders"));
               break;
            case ALL_ASSIMILATE:
               menus.getDialogMenu().getMenuElem(3).setTextE(lang.get("Assimilate") + ": " + lang.get("AllProvinces"));
               break;
            case ALL_INVEST_FESTIVAL:
               menus.getDialogMenu().getMenuElem(3).setTextE(lang.get("Festival") + ": " + lang.get("AllProvinces"));
               break;
            case ALL_PROPAGANDA:
               menus.getDialogMenu().getMenuElem(3).setTextE(lang.get("SpreadPropaganda") + ": " + lang.get("AllProvinces"));
               break;
            case ALL_FORT:
               menus.getDialogMenu().getMenuElem(3).setTextE(lang.get(BuildingsManager.getFort_Name(1)) + ": " + lang.get("AllProvinces"));
               break;
            case ALL_TOWER:
               menus.getDialogMenu().getMenuElem(3).setTextE(lang.get(BuildingsManager.getTower_Name(1)) + ": " + lang.get("AllProvinces"));
               break;
            case ALL_FARM:
               menus.getDialogMenu().getMenuElem(3).setTextE(lang.get(BuildingsManager.getFarm_Name(1)) + ": " + lang.get("AllProvinces"));
               break;
            case ALL_WORKSHOP:
               menus.getDialogMenu().getMenuElem(3).setTextE(lang.get(BuildingsManager.getWorkshop_Name(1)) + ": " + lang.get("AllProvinces"));
               break;
            case ALL_MARKET:
               menus.getDialogMenu().getMenuElem(3).setTextE(lang.get(BuildingsManager.getMarket_Name(1)) + ": " + lang.get("AllProvinces"));
               break;
            case ALL_LIBRARY:
               menus.getDialogMenu().getMenuElem(3).setTextE(lang.get(BuildingsManager.getLibrary_Name(1)) + ": " + lang.get("AllProvinces"));
               break;
            case ALL_ARMOURY:
               menus.getDialogMenu().getMenuElem(3).setTextE(lang.get(BuildingsManager.getArmoury_Name(1)) + ": " + lang.get("AllProvinces"));
               break;
            case ALL_SUPPLIES:
               menus.getDialogMenu().getMenuElem(3).setTextE(lang.get(BuildingsManager.getSupply_Name(1)) + ": " + lang.get("AllProvinces"));
               break;
            case ALL_PORT:
               menus.getDialogMenu().getMenuElem(3).setTextE(lang.get(BuildingsManager.getPort_Name(1)) + ": " + lang.get("AllProvinces"));
               break;
            case ALL_INVEST_ECO:
               menus.getDialogMenu().getMenuElem(3).setTextE(lang.get("Invest") + ", " + lang.get("Economy") + ": " + lang.get("AllProvinces"));
               break;
            case ALL_INVEST_DEV:
               menus.getDialogMenu().getMenuElem(3).setTextE(lang.get("Invest") + ", " + lang.get("Development") + ": " + lang.get("AllProvinces"));
               break;
            case REVERSE_WASTELAND:
               menus.getDialogMenu().getMenuElem(3).setTextE(lang.get("Reverse") + "?");
               break;
            case CONFIRM_END_TURN:
               menus.getDialogMenu().getMenuElem(3).setTextE(lang.get("SumbitOrders"));
               break;
            case START_TUTORIAL:
               menus.getDialogMenu().getMenuElem(3).setTextE(lang.get("StartTheTutorial"));
               break;
            case REMOVE_RANDOM_ALLIANCES_NAMES_BUNDLE:
               menus.getDialogMenu().getMenuElem(3).setTextE(lang.get("AreYouSure") + "?");
               break;
            case REMOVE_TRADE_ZONE:
               menus.getDialogMenu().getMenuElem(3).setTextE(lang.get("AreYouSure") + "?");
               break;
            case SAVE_THE_GAME:
            case SAVE_THE_GAME_OPTIONS:
               menus.getDialogMenu().getMenuElem(3).setTextE(lang.get("SaveTheGame") + "?");
               break;
            case START_CHALLENGE_ID:
               try {
                  menus.getDialogMenu()
                     .getMenuElem(3)
                     .setTextE(
                        lang.get("StartChallenge")
                           + ": #"
                           + ChallengesManager.challengeList.get(ChallengesManager.START_CHALLENGE_ID).ID
                           + " "
                           + lang.getCiv(ChallengesManager.challengeList.get(ChallengesManager.START_CHALLENGE_ID).PLAY_AS)
                           + " -> "
                           + lang.getCiv(ChallengesManager.challengeList.get(ChallengesManager.START_CHALLENGE_ID).FORM_TAG)
                           + "?"
                     );
               } catch (Exception ex) {
                  menus.getDialogMenu().getMenuElem(3).setTextE(lang.get("Error"));
               }
               break;
            case REMOVE_PLAYER:
               menus.getDialogMenu()
                  .getMenuElem(3)
                  .setTextE(lang.get("RemovePlayer") + ": " + core.getCiv(core.getPlayer(PLAYER_TURN_ID).getCivId()).getCivName() + "?");
               break;
            case BECOME_VASSAL:
               menus.getDialogMenu().getMenuElem(3).setTextE(lang.get("BecomeAVassal") + "?");
               break;
            case SAVE_THE_GAME_AS_NEW:
               menus.getDialogMenu().getMenuElem(3).setTextE(lang.get("SaveGameAsNew") + "?");
               break;
            case ALL_NOT_SAVED_PROGRESS_WILL_BE_LOST:
            case ALL_NOT_SAVED_PROGRESS_WILL_BE_LOST2:
               menus.getDialogMenu().getMenuElem(3).setTextE(lang.get("AllNotSavedProgressFromLastGameWillBeLostContinue"));
               break;
            case AGE_OF_CIVILIZATIONS_MENU:
               menus.getDialogMenu().getMenuElem(3).setTextE(lang.get("AgeofCivilizations") + "? " + lang.get("RandomGame") + "?");
               break;
            case GO_TO_WIKI:
               menus.getDialogMenu().getMenuElem(3).setTextE(lang.get("Open") + " " + getwikiinforlink(EDITOR_ACTIVE_GAMEDATA_TAG) + "?");
               break;
            case GO_TO_WIKI_SCENARIO:
               menus.getDialogMenu().getMenuElem(3).setTextE(lang.get("Open") + " " + "https://en.wikipedia.org/wiki/" + EDITOR_ACTIVE_GAMEDATA_TAG + "?");
               break;
            case GO_TO_LINK:
               menus.getDialogMenu().getMenuElem(3).setTextE(lang.get("Open") + " " + GO_TO_LINK + "?");
               break;
            case RELEASE_A_VASSAL:
               menus.getDialogMenu().getMenuElem(3).setTextE(lang.get("ReleaseAVassal") + "?");
               break;
            case ADD_PLAYER:
               menus.getDialogMenu().getMenuElem(3).setTextE(lang.get("AddPlayer") + ": " + core.getCiv(getActiveCivInfoId()).getCivName() + "?");
               break;
            case JOIN_TO_HRE:
               menus.getDialogMenu().getMenuElem(3).setTextE(lang.get("JoinAlliance") + ": " + lang.get("HolyRomanEmpire") + "?");
               break;
            case SHUFFLE_CIVILIZATIONS:
               menus.getDialogMenu().getMenuElem(3).setTextE(lang.get("ShuffleCivilizations") + "?");
               break;
            case GENERATE_SUGGESTED_OWNERS:
               menus.getDialogMenu().getMenuElem(3).setTextE(lang.get("GenerateSuggestedCivilizations") + "?");
               break;
            case GENERATE_PRE_DEFINED_BORDERS:
               menus.getDialogMenu().getMenuElem(3).setTextE(lang.get("GeneratePreDefinedBorders") + "?");
               break;
            case GENERATE_SEA_ROUTES:
               menus.getDialogMenu().getMenuElem(3).setTextE(lang.get("GenerateSeaRoutes") + "?");
               break;
            case MAP_EDITOR_WASTELAND_MAPS_WORLD_FILL:
               menus.getDialogMenu().getMenuElem(3).setTextE(lang.get("AreYouSure") + "?");
               break;
            case DELETE_SAVED_GAME:
               menus.getDialogMenu().getMenuElem(3).setTextE(lang.get("DeleteSavedGame"));
               break;
            case MAP_EDITOR_SEA_ARMY_BOXES_REMOVE:
               menus.getDialogMenu().getMenuElem(3).setTextE(lang.get("Remove") + " " + (MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV2 + 1) + "?");
               break;
            case REMOVE_PRINCE:
               menus.getDialogMenu()
                  .getMenuElem(3)
                  .setTextE(lang.get("Remove") + " " + core.getCiv(hreMgr.getHRE().getPrince(MANAGE_DIPLOMACY_CUSTOMIZE_ALLIANCE_ID)).getCivName() + "?");
               break;
            case CONVERT_ARMY_POSITION_TO_ANOTHER_SCALE:
            case CONVERT_PORT_POSITION_TO_ANOTHER_SCALE:
               menus.getDialogMenu()
                  .getMenuElem(3)
                  .setTextE(
                     lang.get("AreYouSure")
                        + "? "
                        + lang.get("Scale")
                        + " "
                        + map.getMapScale(map.getActiveMapIDN())
                        + " -> "
                        + lang.get("Scale")
                        + " "
                        + MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV2
                        + "?"
                  );
               break;
            case MANAGE_DIPLOMACY_REMOVE_CIVILIZATION_FROM_ALLIANCE:
               menus.getDialogMenu().getMenuElem(3).setTextE(lang.get("Remove") + " " + core.getCiv(MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV1).getCivName() + "?");
               break;
            case REMOVE_CITY:
               FileHandle fileData = FileManager.loadFile("map/" + map.getFileActiveMapPath() + "data/" + "cities/" + EDITOR_ACTIVE_GAMEDATA_TAG);

               try {
                  editorCity = (City)deserialize(fileData.readBytes());
                  menus.getDialogMenu().getMenuElem(3).setTextE(lang.get("Remove") + " " + editorCity.getCityName() + "?");
               } catch (ClassNotFoundException var3) {
               } catch (IOException var4) {
               }
         }
      } catch (IndexOutOfBoundsException ex) {
         exceptionStack(ex);
      }

      menus.getDialogMenu().setVisibleM(true);
   }

   public static final void dialog_True() {
      ME_Hover_v2.resetAnimation();

      try {
         switch (dialogType) {
            case EXIT_GAME:
               System.exit(0);
               return;
            case SELECT_CIVILIZATION:
               if (core.getPlayer(iSelectCivilizationPlayerID).getCivId() > 0) {
                  core.disableDrawCivilizationRegions(core.getPlayer(iSelectCivilizationPlayerID).getCivId());
               }

               core.getPlayer(iSelectCivilizationPlayerID).setCivId(core.getProv(core.getActiveProvID()).getCivId());
               core.enableDrawCivilizationRegions(core.getPlayer(iSelectCivilizationPlayerID).getCivId(), 0);
               menus.setMenuID(View.eNEWGAME_PLAYERS);
               map.getMpC().centerToProvID(core.getCiv(core.getPlayer(iSelectCivilizationPlayerID).getCivId()).getCapitalProvID());
               core.setActiveProvID(-1);
               return;
            case PAUSE_GAME:
               map.getMpS().setNewCurrentScaleByButton2(0.175F);
               menus.setMenuID(View.eGAMES);
               menus.setOrderOfMenu_Games();
               map.getMpB().updateWorldMap_Shaders();
               mapModesManager.disableAllViews();
               tutorialManager.updateDrawTutorial(false);
               return;
            case CREATE_RANDOM_GAME_EXIT_MAIN_MENU:
               Menu_RandomGame.backToGames();
               return;
            case PEACE_TREATY_BACK_ARE_YOU_SURE:
               Menu_PeaceTreaty.backToInGame();
               return;
            case SEND_DEMANDS:
               GameManager.sendPeaceTreaty(
                  core.getWar(peaceTreatyData.peaceTreatyGD.iWarID).getIsAggressor(core.getPlayer(PLAYER_TURN_ID).getCivId()),
                  core.getPlayer(PLAYER_TURN_ID).getCivId(),
                  peaceTreatyData.peaceTreatyGD
               );
               Menu_PeaceTreaty.backToInGame();
               menus.setVisible_Menu_InGame_CurrentWars(true);
               if (menus.getVisibleInGame_WarDetails()) {
                  menus.setVisibleInGame_WarDetails(false);
               }

               toastM.addM(lang.get("Sent") + "!", COLOR_POSITIVE);
               toastM.setTimeInView(3500);
               return;
            case PEACE_TREARY_ACCEPT:
               GameManager.acceptPeaceTreaty(core.getPlayer(PLAYER_TURN_ID).getCivId(), core.sRespondToPeaceTreatyID);
               Menu_PeaceTreaty_Response.backToInGame();
               menus.setVisible_Menu_InGame_CurrentWars(true);
               return;
            case PEACE_TREARY_REFUSE:
               GameManager.declinePeaceTreaty(core.getPlayer(PLAYER_TURN_ID).getCivId(), core.sRespondToPeaceTreatyID);
               Menu_PeaceTreaty_Response.backToInGame();
               toastM.addM(lang.get("Refused"), COLOR_NEGATIVE_2);
               menus.setVisible_Menu_InGame_CurrentWars(true);
               return;
            case ABADON:
               if (gameAction.abandonProvince(Menu_InGame_AbandonProvince.iProvinceID, core.getPlayer(PLAYER_TURN_ID).getCivId())) {
                  toastM.addM(lang.get("Abandoned") + "!", COLOR_POSITIVE);
                  toastM.setTimeInView(3500);
                  core.setActiveProvID(-1);
                  core.setActiveProvID(Menu_InGame_AbandonProvince.iProvinceID);
                  if (menus.getInGame_ProvincemMore_Visible()) {
                     menus.setVisible_InGame_ProvinceMore(false, false);
                  }

                  gameAction.buildRank_Score(core.getPlayer(PLAYER_TURN_ID).getCivId());
                  Core.addSimpleTask(
                     new Core.SimpleTask("buildCivilizationRegions" + core.getPlayer(PLAYER_TURN_ID).getCivId(), core.getPlayer(PLAYER_TURN_ID).getCivId()) {
                        @Override
                        public void update() {
                           try {
                              CFG.core.buildCivilizationRegions(this.id);
                           } catch (Exception var2) {
                           }
                        }
                     }
                  );
               }

               updateActiveCivilizationInfoInGame();
               menus.updateInGameTopAll(core.getPlayer(PLAYER_TURN_ID).getCivId());
               menus.setVisibleInGame_SendMessage(false);
               return;
            case LEAVE_HRE:
               try {
                  core.getCiv(core.getPlayer(PLAYER_TURN_ID).getCivId()).setIsPartOfHolyRomanEmpire(false);
                  hreMgr.holyRomanEmpire.removeElector(core.getPlayer(PLAYER_TURN_ID).getCivId());
                  hreMgr.holyRomanEmpire.removePrince(core.getPlayer(PLAYER_TURN_ID).getCivId());
                  menus.rebuildMenu_InGame_Infobox(
                     lang.get("LeaveAlliance") + ": " + lang.get("HolyRomanEmpire"), GameCalendar.getCurrDate(), Images.infoDiplomacy
                  );
               } catch (Exception var17) {
               }

               return;
            case DISSOLVE_HRE:
               try {
                  hreMgr.holyRomanEmpire.dissolveHRE();
                  menus.rebuildMenu_InGame_Infobox(
                     lang.get("DisolveAlliance") + ": " + lang.get("HolyRomanEmpire"), GameCalendar.getCurrDate(), Images.infoDiplomacy
                  );
               } catch (Exception var16) {
               }

               return;
            case UNITE_HRE:
               try {
                  hreMgr.holyRomanEmpire.uniteHRE(core.getPlayer(PLAYER_TURN_ID).getCivId());
                  menus.rebuildMenu_InGame_Infobox(
                     lang.get("UniteTheAlliance") + ": " + lang.get("HolyRomanEmpire"), GameCalendar.getCurrDate(), Images.infoDiplomacy
                  );

                  try {
                     if (core.getCiv(core.getPlayer(PLAYER_TURN_ID).getCivId()).getNumOfProvs() > 0) {
                        Menu_InGame_CivilizationView.iCivID = core.getPlayer(PLAYER_TURN_ID).getCivId();
                        core.getPlayer(PLAYER_TURN_ID).iBefore_PosX = map.getMpC().getPX();
                        core.getPlayer(PLAYER_TURN_ID).iBefore_PosY = map.getMpC().getPY();
                        core.getPlayer(PLAYER_TURN_ID).fBefore_Scale = map.getMpS().getCurrSc();
                        core.getPlayer(PLAYER_TURN_ID).iBefore_ActiveProvince = core.getActiveProvID();
                        core.getPlayer(PLAYER_TURN_ID).iACTIVE_VIEW_MODE = mapModesManager.getActiveMapModeID();
                        mapModesManager.disableAllViews();
                        menus.setMenuID(View.eINGAME_CIV_VIEW);
                        if (FOG_OF_WAR == 2) {
                           core.enableDrawCivilizationRegions_FogOfWar(Menu_InGame_CivilizationView.iCivID, 0);
                        } else {
                           core.enableDrawCivilizationRegions(Menu_InGame_CivilizationView.iCivID, 0);
                        }

                        map.getMpB().updateWorldMap_Shaders();
                        toastM.addM(lang.get("UniteTheAlliance") + ": " + lang.get("HolyRomanEmpire"), COLOR_TEXT_NUM_OF_PROVINCES);
                        toastM.setTimeInView(1500);
                     }
                  } catch (Exception ex) {
                     Menu_InGame_CivilizationView.iCivID = core.getPlayer(PLAYER_TURN_ID).getCivId();
                  }
               } catch (Exception var15) {
               }

               return;
            case INVITE_TO_HRE:
               try {
                  if (core.getPlayer(PLAYER_TURN_ID).playerGD.INVITED_CIVS_HRE >= GameValues.gvHre.MAX_INVITED_CIVS) {
                     menus.rebuildMenu_InGame_Infobox(
                        lang.get("InviteCivilization")
                           + ": "
                           + lang.get("Limit")
                           + ": "
                           + core.getPlayer(PLAYER_TURN_ID).playerGD.INVITED_CIVS_HRE
                           + " / "
                           + GameValues.gvHre.MAX_INVITED_CIVS,
                        GameCalendar.getCurrDate(),
                        Images.infoDiplomacy
                     );
                     toastM.addM(
                        lang.get("InviteCivilization")
                           + ": "
                           + lang.get("Limit")
                           + ": "
                           + core.getPlayer(PLAYER_TURN_ID).playerGD.INVITED_CIVS_HRE
                           + " / "
                           + GameValues.gvHre.MAX_INVITED_CIVS,
                        COLOR_NEGATIVE_1
                     );
                  } else {
                     int civID = getActiveCivInfoId();
                     if (!(core.getCiv(civID).getRelationD(core.getPlayer(PLAYER_TURN_ID).getCivId()) >= GameValues.gvHre.REQUIRED_RELATION)) {
                        menus.rebuildMenu_InGame_Infobox(
                           lang.get("InviteCivilization") + ": " + lang.get("RequiredRelations") + ": " + GameValues.gvHre.REQUIRED_RELATION,
                           GameCalendar.getCurrDate(),
                           Images.infoDiplomacy
                        );
                        toastM.addM(
                           lang.get("InviteCivilization") + ": " + lang.get("RequiredRelations") + ": " + GameValues.gvHre.REQUIRED_RELATION, COLOR_NEGATIVE_1
                        );
                     } else {
                        core.getPlayer(PLAYER_TURN_ID).playerGD.INVITED_CIVS_HRE++;
                        hreMgr.getHRE().addPrince(civID);

                        for (int a = 0; a < core.getCiv(civID).getNumOfProvs(); a++) {
                           hreMgr.getHRE().addPrince(core.getCiv(civID).getProvID(a));
                        }

                        menus.rebuildMenu_InGame_Infobox(
                           lang.get("InviteCivilization") + ": " + lang.get("Accepted") + ": " + core.getCiv(civID).getCivName(),
                           GameCalendar.getCurrDate(),
                           Images.infoDiplomacy
                        );
                        toastM.addM(lang.get("Accepted"), COLOR_POSITIVE);
                     }
                  }
               } catch (Exception var24) {
               }

               return;
            case JOIN_A_WAR_AGGRESSORS:
               GameManager.joinAWar(
                  core.getPlayer(PLAYER_TURN_ID).getCivId(),
                  core.getWar(Menu_InGame_WarDetails.WAR_ID).getAggressorID(0).getCivID(),
                  core.getWar(Menu_InGame_WarDetails.WAR_ID).getDefenderID(0).getCivID()
               );
               menus.setVisible_Menu_InGame_CurrentWars(true);
               menus.rebuildInGame_WarDetails();
               menus.rebuildInGame_Messages();
               menus.rebuildMenu_InGame_War(core.getPlayer(PLAYER_TURN_ID).getCivId(), core.getWar(Menu_InGame_WarDetails.WAR_ID).getDefenderID(0).getCivID());
               return;
            case JOIN_A_WAR_DEFENDERS:
               GameManager.joinAWar(
                  core.getPlayer(PLAYER_TURN_ID).getCivId(),
                  core.getWar(Menu_InGame_WarDetails.WAR_ID).getDefenderID(0).getCivID(),
                  core.getWar(Menu_InGame_WarDetails.WAR_ID).getAggressorID(0).getCivID()
               );
               menus.setVisible_Menu_InGame_CurrentWars(true);
               menus.rebuildInGame_WarDetails();
               menus.rebuildInGame_Messages();
               menus.rebuildMenu_InGame_War(core.getPlayer(PLAYER_TURN_ID).getCivId(), core.getWar(Menu_InGame_WarDetails.WAR_ID).getAggressorID(0).getCivID());
               return;
            case COLONIZE_PROVINCE:
               int nProvID = core.getActiveProvID();
               if (GameManager.colonizeProvince(nProvID, core.getPlayer(PLAYER_TURN_ID).getCivId(), false)) {
                  menus.rebuildMenu_InGame_CityHaveBeenFounded(nProvID, core.getPlayer(PLAYER_TURN_ID).getCivId());
               }

               menus.setVisible_InGame_ProvinceAction_Colonize(false);
               Core.addSimpleTask(
                  new Core.SimpleTask("buildCivilizationRegions" + core.getPlayer(PLAYER_TURN_ID).getCivId(), core.getPlayer(PLAYER_TURN_ID).getCivId()) {
                     @Override
                     public void update() {
                        try {
                           CFG.core.buildCivilizationRegions(this.id);
                        } catch (Exception var2) {
                        }
                     }
                  }
               );
               SFXManager.playSound(age.of.civilizations2.jakowski.lukasz.SFXManager.SFX_MOVE_ARMY2);
               menus.updateInGameTopAll(core.getPlayer(PLAYER_TURN_ID).getCivId());
               menus.setVisible_Menu_InGame_CurrentWars(true);
               return;
            case END_GAME_SPECTACTOR:
               try {
                  if (!SPECTATOR_MODE) {
                     int tNumOfPlayersInGame = 0;

                     for (int i = 0; i < core.getPlayersSize(); i++) {
                        if (core.getCiv(core.getPlayer(i).getCivId()).getNumOfProvs() > 0 && i != PLAYER_TURN_ID) {
                           tNumOfPlayersInGame++;
                        }
                     }

                     if (tNumOfPlayersInGame == 0) {
                        startTheGameData = new Start_The_Game_Data(true);
                        Menu_StartTheGame_Reverse.END_GAME_MODE = false;
                        menus.setMenuID(View.eEND_THE_GAME);
                     } else {
                        Menu_InGame_EndOfGame.clickBack();
                     }
                  }
               } catch (IndexOutOfBoundsException ex) {
                  exceptionStack(ex);
               } catch (Exception ex) {
                  exceptionStack(ex);
               }

               return;
            case END_GAME_EXIT_MAIN_MENU:
               startTheGameData = new Start_The_Game_Data(true);
               Menu_StartTheGame_Reverse.END_GAME_MODE = true;
               menus.setMenuID(View.eEND_THE_GAME);
               return;
            case END_GAME_ONE_MORE_TURN:
               Menu_InGame_EndOfGame.clickBack();
               return;
            case CONTINUE_AFTER_END_GAME:
               Menu_Victory.clickBack();
               gameAction.hideExtraViews();
               menus.setVisible_InGame_EndOfGame(true);
               return;
            case FIGHT_COALITION:
               int onCivID = gameAction.fightCoalition(core.getPlayer(PLAYER_TURN_ID).getCivId());

               try {
                  if (onCivID >= 0) {
                     updateActiveCivilizationInfoInGame();

                     for (int i = 0; i < core.getCiv(onCivID).getNumOfProvs(); i++) {
                        core.getProv(core.getCiv(onCivID).getProvID(i)).updateDrawArmyInProv();
                     }

                     menus.rebuildMenu_InGame_War(core.getPlayer(PLAYER_TURN_ID).getCivId(), onCivID);
                     menus.setVisible_Menu_InGame_CurrentWars(true);
                     if (mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_DIPLOMACY_MODE) {
                        mapModesManager.disableAllViews();
                     }

                     if (menus.getVisibleInGame_WarDetails()) {
                        menus.rebuildInGame_WarDetails();
                     }

                     if (menus.getVisibleInGame_WarPreparations()) {
                        menus.setVisibleInGame_WarPreparations(false);
                     }
                  }
               } catch (Exception var21) {
               }

               SFXManager.playSound(age.of.civilizations2.jakowski.lukasz.SFXManager.SFX_WAR2);
               return;
            case EXIT_CREATOR:
               core.setActiveProvID(-1);
               menus.setMenuID(View.eEDITOR_SCENARIOS);
               map.getMpC().centerToRandomMapPos();
               Menu_CreateScenario_Settings.disposePreview();
               return;
            case PEACE_TREATY_TAKE_ALL:
               for (int i = 0; i < peaceTreatyData.peaceTreatyGD.civsDataDefenders.size(); i++) {
                  if (peaceTreatyData.peaceTreatyGD.civsDataDefenders.get(i).iCivID == MANAGE_DIPLOMACY_CUSTOMIZE_ALLIANCE_ID) {
                     for (int j = 0; j < peaceTreatyData.peaceTreatyGD.civsDataDefenders.get(i).lProvincesLost.size(); j++) {
                        if (peaceTreatyData.drawProvOwners.get(peaceTreatyData.peaceTreatyGD.civsDataDefenders.get(i).lProvincesLost.get(j)).isTaken < 0
                           && (
                              core.getProv(peaceTreatyData.peaceTreatyGD.civsDataDefenders.get(i).lProvincesLost.get(j)).getCivId()
                                    == peaceTreatyData.brushCivID
                                 || core.getProv(peaceTreatyData.peaceTreatyGD.civsDataDefenders.get(i).lProvincesLost.get(j)).getTrueOwnerOfProv()
                                    == peaceTreatyData.brushCivID
                           )) {
                           peaceTreatyData.takeProvince(
                              peaceTreatyData.peaceTreatyGD.civsDataDefenders.get(i).lProvincesLost.get(j),
                              peaceTreatyData.brushCivID,
                              core.getPlayer(peaceTreatyData.playerTurnID).getCivId()
                           );
                        }
                     }

                     return;
                  }
               }

               for (int i = 0; i < peaceTreatyData.peaceTreatyGD.civsDataAggressors.size(); i++) {
                  if (peaceTreatyData.peaceTreatyGD.civsDataAggressors.get(i).iCivID == MANAGE_DIPLOMACY_CUSTOMIZE_ALLIANCE_ID) {
                     for (int j = 0; j < peaceTreatyData.peaceTreatyGD.civsDataAggressors.get(i).lProvincesLost.size(); j++) {
                        if (peaceTreatyData.drawProvOwners.get(peaceTreatyData.peaceTreatyGD.civsDataAggressors.get(i).lProvincesLost.get(j)).isTaken < 0
                           && (
                              core.getProv(peaceTreatyData.peaceTreatyGD.civsDataAggressors.get(i).lProvincesLost.get(j)).getCivId()
                                    == peaceTreatyData.brushCivID
                                 || core.getProv(peaceTreatyData.peaceTreatyGD.civsDataAggressors.get(i).lProvincesLost.get(j)).getTrueOwnerOfProv()
                                    == peaceTreatyData.brushCivID
                           )) {
                           peaceTreatyData.takeProvince(
                              peaceTreatyData.peaceTreatyGD.civsDataAggressors.get(i).lProvincesLost.get(j),
                              peaceTreatyData.brushCivID,
                              core.getPlayer(peaceTreatyData.playerTurnID).getCivId()
                           );
                        }
                     }

                     return;
                  }
               }

               return;
            case CREATE_SCENARIO_REMOVE_CIVILIZATION:
               toastM.addM(core.getCiv(core.getProv(iCreateScenario_ActiveProvinceID).getCivId()).getCivName() + " - " + lang.get("Removed"));
               toastM.setTimeInView(2500);
               core.disableDrawCivilizationRegions(core.getProv(iCreateScenario_ActiveProvinceID).getCivId());
               core.createScenarioRemoveCivilization(core.getProv(iCreateScenario_ActiveProvinceID).getCivId());
               updateCreateScenario_Civilizations();
               menus.rebuildCreateScenario_Civilizations_Suggest();
               core.setActiveProvID(core.getActiveProvID());
               return;
            case CREATE_SCENARIO_ASSIGN_CIVILIZATION:
               core.disableDrawCivilizationRegions(createScenarioAssignProvsCiv);
               createScenarioAssignProvsCiv = core.getProv(core.getActiveProvID()).getCivId();
               core.enableDrawCivilizationRegions(createScenarioAssignProvsCiv, 0);
               return;
            case TRADE_REQUEST_SELECT_CIV:
               if (Menu_InGame_TradeRequest_SelectCiv.typeOfAction == Menu_InGame_SelectProvinces.TypeOfAction.TRADE_LEFT_DECLAREWAR) {
                  tradeRequest.listLEFT.iDeclareWarOnCivID = core.getProv(core.getActiveProvID()).getCivId();
               } else if (Menu_InGame_TradeRequest_SelectCiv.typeOfAction == Menu_InGame_SelectProvinces.TypeOfAction.TRADE_RIGHT_DECLAREWAR) {
                  tradeRequest.listRight.iDeclareWarOnCivID = core.getProv(core.getActiveProvID()).getCivId();
               } else if (Menu_InGame_TradeRequest_SelectCiv.typeOfAction == Menu_InGame_SelectProvinces.TypeOfAction.TRADE_LEFT_COALITION) {
                  tradeRequest.listLEFT.iFormCoalitionAgainst = core.getProv(core.getActiveProvID()).getCivId();
               } else if (Menu_InGame_TradeRequest_SelectCiv.typeOfAction == Menu_InGame_SelectProvinces.TypeOfAction.TRADE_RIGHT_COALITION) {
                  tradeRequest.listRight.iFormCoalitionAgainst = core.getProv(core.getActiveProvID()).getCivId();
               }

               menus.setMenuID(View.eINGAME);
               menus.rebuildInGame_TradeRequest_Just();
               RenderProvince.updateDrawProvinces();
               mapModesManager.setActiveMapModeID(core.getPlayer(PLAYER_TURN_ID).iACTIVE_VIEW_MODE);
               return;
            case SAVE_SCENARIO:
               core.saveScenario();
               backToMenu = View.eEDITOR_SCENARIOS;
               menus.setMenuID(View.eGENERATE_PREVIEW);
               Menu_CreateScenario_Settings.disposePreview();
               return;
            case CREATE_SCENARIO_REMOVE_EVENT:
               eventsManager.removeEvent(eventsManager.createEvent_EditEventID);
               menus.setVisibleCreateScenario_Events_Edit(false);
               return;
            case CONFIRM_LANGUAGE:
               menus.getInSelectLanguage_OnBackPressed();
               return;
            case CREATE_SCENARIO_EVENTS_EDIT_BACK:
               menus.setVisibleCreateScenario_Events_Edit(false);
               return;
            case CREATE_SCENARIO_EVENTS_EDIT_SAVE:
               eventsManager.setEvent(eventsManager.createEvent_EditEventID, eventsManager.createScenarioEvents);
               menus.setVisibleCreateScenario_Events_Edit(false);
               return;
            case SURRENDER:
               menus.setVisible_InGame_Options(false);
               menus.setMenuID(View.eDEFEAT);
               map.getMpB().updateWorldMap_Shaders();
               return;
            case FORM_A_CIV:
               if (formCiv(core.getPlayer(PLAYER_TURN_ID).getCivId())) {
                  Core.addSimpleTask(
                     new Core.SimpleTask("InfoBoxFormCiv_Player") {
                        @Override
                        public void update() {
                           CFG.menus
                              .rebuildMenu_InGame_Infobox(
                                 CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getCivName(),
                                 GameCalendar.getCurrDate(),
                                 Images.infoDiplomacy
                              );
                        }
                     }
                  );
               }

               setActiveCivInfoId(activeCivInfoId);
               menus.setMenuIDWithoutAnim(View.eINGAME);
               menus.setVisible_InGame_CivInfo(false);
               map.getMpB().updateWorldMap_Shaders();
               core.setActiveProvID(core.getCiv(core.getPlayer(PLAYER_TURN_ID).getCivId()).getCapitalProvID());
               core.getPlayer(PLAYER_TURN_ID).loadPlayersFlag();

               try {
                  if (!GameValues.gvInGame.CIV_DECISIONS_SHOW_ALL_FORMABLE_CIVS) {
                     menus.setVisibleInGame_SendMessage(false);
                  }
               } catch (Exception ex) {
                  exceptionStack(ex);
               }

               AchievementsManager.unlockFormable(core.getCiv(core.getPlayer(PLAYER_TURN_ID).getCivId()).getCivTag());
               return;
            case DESELET_ALL_SELECTED_PROVINCES:
               core.getProvSelected().clearSelectedProvinces();
               selectMode = true;
               return;
            case DESELET_ALL_SELECTED_PROVINCES_CREATE_A_VASSAL:
               core.getProvSelected().clearSelectedProvinces();
               selectMode = true;
               createVassalData.iCapitalProvinceID = -1;
               updateCreateAVassalCivInfo();
               return;
            case DESELET_ALL_SELECTED_PROVINCES_CREATE_HOLY_ROMAN_EMPIRE:
               core.getProvSelected().clearSelectedProvinces();
               selectMode = true;

               for (int i = 0; i < core.getProvinSize(); i++) {
                  core.getProv(i).setIsPartOfHolyRomanEmpire(false);
               }

               for (int i = 1; i < core.getCivsSize(); i++) {
                  core.getCiv(i).setIsPartOfHolyRomanEmpire(false);
               }

               hreMgr.initHolyRomanEmpire();
               menus.rebuildCreateScenario_HolyRomanEmpire_Princes();
               return;
            case NO_ORDERS:
               gameAction.nextTurn();
               return;
            case ALL_ASSIMILATE:
               assimilateAll();
               if (menus.getVisible_InGame_CivInfo() && core.getPlayer(PLAYER_TURN_ID).getCivId() == activeCivInfoId) {
                  menus.rebuildInGame_Civ_Info_Decisions();
               }

               return;
            case ALL_INVEST_FESTIVAL:
               festivalAll();
               if (menus.getVisible_InGame_CivInfo() && core.getPlayer(PLAYER_TURN_ID).getCivId() == activeCivInfoId) {
                  menus.rebuildInGame_Civ_Info_Decisions();
               }

               return;
            case ALL_PROPAGANDA:
               GameManager.spreadPropaganda_AllProvinces(core.getPlayer(PLAYER_TURN_ID).getCivId(), Menu_InGame_View_Happiness.iCivID);
               break;
            case ALL_FORT:
               core.fortAllProvinces(core.getPlayer(PLAYER_TURN_ID).getCivId());
               if (menus.getInGame_ProvincemMore_Visible()) {
                  menus.setVisible_InGame_MoreAll(true, true);
               }

               if (mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_LEVEL_OF_FORTIFICATIONS_MODE && menus.getVisible_InGame_View_Stats()) {
                  menus.setVisible_InGame_ViewBForts(true);
               }

               return;
            case ALL_TOWER:
               core.towerAllProvinces(core.getPlayer(PLAYER_TURN_ID).getCivId());
               if (menus.getInGame_ProvincemMore_Visible()) {
                  menus.setVisible_InGame_MoreAll(true, true);
               }

               if (mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_LEVEL_OF_WATCH_TOWER_MODE && menus.getVisible_InGame_View_Stats()) {
                  menus.setVisible_InGame_ViewBTowers(true);
               }

               return;
            case ALL_FARM:
               core.farmAllProvinces(core.getPlayer(PLAYER_TURN_ID).getCivId());
               if (menus.getInGame_ProvincemMore_Visible()) {
                  menus.setVisible_InGame_MoreAll(true, true);
               }

               if (mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_LEVEL_OF_FARM_MODE && menus.getVisible_InGame_View_Stats()) {
                  menus.setVisible_InGame_ViewBFarms(true);
               }

               return;
            case ALL_WORKSHOP:
               core.workshopAllProvinces(core.getPlayer(PLAYER_TURN_ID).getCivId());
               if (menus.getInGame_ProvincemMore_Visible()) {
                  menus.setVisible_InGame_MoreAll(true, true);
               }

               if (mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_LEVEL_OF_WORKSHOP_MODE && menus.getVisible_InGame_View_Stats()) {
                  menus.setVisible_InGame_ViewBWorkshop(true);
               }

               return;
            case ALL_MARKET:
               core.marketAllProvinces(core.getPlayer(PLAYER_TURN_ID).getCivId());
               if (menus.getInGame_ProvincemMore_Visible()) {
                  menus.setVisible_InGame_MoreAll(true, true);
               }

               if (mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_LEVEL_OF_MARKET_MODE && menus.getVisible_InGame_View_Stats()) {
                  menus.setVisible_InGame_ViewBMarket(true);
               }

               return;
            case ALL_LIBRARY:
               core.libraryAllProvinces(core.getPlayer(PLAYER_TURN_ID).getCivId());
               if (menus.getInGame_ProvincemMore_Visible()) {
                  menus.setVisible_InGame_MoreAll(true, true);
               }

               if (mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_LEVEL_OF_LIBRARY_MODE && menus.getVisible_InGame_View_Stats()) {
                  menus.setVisible_InGame_ViewBLibrary(true);
               }

               return;
            case ALL_ARMOURY:
               core.armouryAllProvinces(core.getPlayer(PLAYER_TURN_ID).getCivId());
               if (menus.getInGame_ProvincemMore_Visible()) {
                  menus.setVisible_InGame_MoreAll(true, true);
               }

               if (mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_LEVEL_OF_ARMOURY_MODE && menus.getVisible_InGame_View_Stats()) {
                  menus.setVisible_InGame_ViewBArmoury(true);
               }

               return;
            case ALL_SUPPLIES:
               core.suppliesAllProvinces(core.getPlayer(PLAYER_TURN_ID).getCivId());
               if (menus.getInGame_ProvincemMore_Visible()) {
                  menus.setVisible_InGame_MoreAll(true, true);
               }

               if (mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_LEVEL_OF_SUPPLY_MODE && menus.getVisible_InGame_View_Stats()) {
                  menus.setVisible_InGame_ViewBSupply(true);
               }

               return;
            case ALL_PORT:
               core.pALPR(core.getPlayer(PLAYER_TURN_ID).getCivId());
               if (menus.getInGame_ProvincemMore_Visible()) {
                  menus.setVisible_InGame_MoreAll(true, true);
               }

               if (mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_LEVEL_OF_PORT_MODE && menus.getVisible_InGame_View_Stats()) {
                  menus.setVisible_InGame_ViewBPorts(true);
               }

               return;
            case ALL_INVEST_ECO:
               investAllEconomy();
               if (menus.getVisible_InGame_CivInfo() && core.getPlayer(PLAYER_TURN_ID).getCivId() == activeCivInfoId) {
                  menus.rebuildInGame_Civ_Info_Decisions();
               }

               return;
            case ALL_INVEST_DEV:
               investAllDevelopment();
               if (menus.getVisible_InGame_CivInfo() && core.getPlayer(PLAYER_TURN_ID).getCivId() == activeCivInfoId) {
                  menus.rebuildInGame_Civ_Info_Decisions();
               }

               return;
            case REVERSE_WASTELAND:
               for (int i = 0; i < core.getProvinSize(); i++) {
                  if (!core.getProv(i).getSeaProv()) {
                     if (core.getProv(i).getWastelandLvl() < 0) {
                        core.getProv(i).setWastelandLvl(0);
                     } else {
                        core.getProv(i).setWastelandLvl(-1);
                     }
                  }
               }

               updateNumOfAvailableProvinces();
               core.buildWastelandLevels();
               toastM.addM(lang.get("Done"));
               return;
            case CONFIRM_END_TURN:
               gameAction.nextTurn();
               return;
            case START_TUTORIAL:
               if (SaveGameManager.gameCanBeContinued) {
                  core.setActiveProvID(-1);
                  RANDOM_FILL = false;
                  RANDOM_PLACEMENT = false;
                  PLAYER_TURN_ID = 0;
                  core.getPlayer(0).initMetProvince(true);
                  core.loadScenario(false);
                  core.initPlayers();
                  SaveGameManager.gameCanBeContinued = false;
                  Menu_Games.clickNewGame();
                  menus.rebuildCivs_Info_Players();
                  RenderProvince.updateDrawProvinces();
               }

               FOG_OF_WAR = 1;
               SPECTATOR_MODE = false;
               AGE_OF_CHAOS_MODE = false;
               core.initPlayers();
               PLAYER_TURN_ID = 0;
               if (ideologiesMgr.getIdeologyID(core.getCiv(core.getPlayer(0).getCivId()).getIdeology()).CAN_BECOME_CIVILIZED >= 0) {
                  for (int i = 1; i < core.getCivsSize(); i++) {
                     if (core.getCiv(i).getNumOfProvs() > 0 && ideologiesMgr.getIdeologyID(core.getCiv(i).getIdeology()).CAN_BECOME_CIVILIZED < 0) {
                        core.getPlayer(0).setCivId(i);
                        break;
                     }
                  }
               }

               if (core.getProv(core.getCiv(core.getPlayer(PLAYER_TURN_ID).getCivId()).getCapitalProvID()).getLvlOfPort() >= 0) {
                  core.getProv(core.getCiv(core.getPlayer(PLAYER_TURN_ID).getCivId()).getCapitalProvID()).setLvlOfPort(1);
               }

               for (int i = 0; i < core.getProv(core.getCiv(core.getPlayer(PLAYER_TURN_ID).getCivId()).getCapitalProvID()).getNeighProvincesSize(); i++) {
                  core.getProv(core.getProv(core.getCiv(core.getPlayer(PLAYER_TURN_ID).getCivId()).getCapitalProvID()).getNeighProvinces(i))
                     .setWastelandLvl(-1);
                  core.getProv(core.getProv(core.getCiv(core.getPlayer(PLAYER_TURN_ID).getCivId()).getCapitalProvID()).getNeighProvinces(i))
                     .setCivId(core.getPlayer(PLAYER_TURN_ID).getCivId(), false, false);
               }

               core.getProv(core.getCiv(core.getPlayer(PLAYER_TURN_ID).getCivId()).getCapitalProvID()).setLvlOfFarm(1);
               if (core.getCiv(core.getPlayer(PLAYER_TURN_ID).getCivId()).getGold() < 5000L) {
                  core.getCiv(core.getPlayer(PLAYER_TURN_ID).getCivId()).setGold(5000L);
               }

               int decWarOn = -1;

               for (int i = 1; i < core.getCivsSize(); i++) {
                  if (i != core.getPlayer(PLAYER_TURN_ID).getCivId() && core.getCiv(i).getNumOfProvs() > 0) {
                     decWarOn = i;
                     break;
                  }
               }

               if (decWarOn > 0) {
                  core.setCivTruce(core.getPlayer(PLAYER_TURN_ID).getCivId(), decWarOn, 0);
                  core.setCivNonAggressionPact(core.getPlayer(PLAYER_TURN_ID).getCivId(), decWarOn, 0);
                  core.declareWar(decWarOn, core.getPlayer(PLAYER_TURN_ID).getCivId(), false);
               }

               core.setActiveProvID(core.getActiveProvID());
               Menu_CreateNewGame.newGame();
               tutorialManager.startTutorial();
               if (core.getProv(core.getCiv(core.getPlayer(PLAYER_TURN_ID).getCivId()).getCapitalProvID()).getArmyID(0) <= 0) {
                  core.getProv(core.getCiv(core.getPlayer(PLAYER_TURN_ID).getCivId()).getCapitalProvID()).updateArmy4(750);
               }

               return;
            case REMOVE_RANDOM_ALLIANCES_NAMES_BUNDLE:
               editorAlliancesNames_GameData.removeBundle(EDIT_ALLIANCE_NAMES_BUNDLE_ID);
               menus.setMenuID(View.eGAME_EDITOR_ALLIANCE_NAMES_PACKAGE_CREATE);
               return;
            case REMOVE_TRADE_ZONE:
            default:
               return;
            case SAVE_THE_GAME:
               SaveGameManager.saveRequest = true;
               toastM.addM(lang.get("GameWillBeSavedInNextTurn"), COLOR_TEXT_NUM_OF_PROVINCES);
               toastM.setTimeInView(4500);
               menus.rebuildMenu_InGame_Infobox(lang.get("GameWillBeSavedInNextTurn"), GameCalendar.getCurrDate(), Images.infoDiplomacy);
               menus.setVisible_Menu_InGame_CurrentWars(true);
               return;
            case SAVE_THE_GAME_OPTIONS:
               SaveGameManager.saveRequest = true;
               toastM.addM(lang.get("GameWillBeSavedInNextTurn"), COLOR_TEXT_NUM_OF_PROVINCES);
               toastM.setTimeInView(4500);
               menus.rebuildMenu_InGame_Infobox(lang.get("GameWillBeSavedInNextTurn"), GameCalendar.getCurrDate(), Images.infoDiplomacy);
               menus.setVisible_Menu_InGame_CurrentWars(true);
               Menu_InGame_Options.clickBack();
               return;
            case START_CHALLENGE_ID:
               try {
                  map.getMpC().centerToRandomMapPos();
               } catch (Exception var12) {
               }

               try {
                  int scenarioID = core.getGameScenars()
                     .getScenarioIDbyTag(ChallengesManager.challengeList.get(ChallengesManager.START_CHALLENGE_ID).SCENARIO_TAG);
                  if (scenarioID >= 0) {
                     SaveGameManager.gameCanBeContinued = false;
                     core.setActiveProvID(-1);
                     mapModesManager.disableAllViews();
                     core.setScenarioID(scenarioID);
                     Menu_LoadScenario.editor = false;
                     Menu_LoadScenario.goToView = View.eCREATE_NEW_GAME;
                     Menu_LoadScenario.loadActionEND = 10;
                     menus.setMenuIDWithoutAnim(View.eLOAD_SCENARIO);
                     ChallengesManager.STARTED_CHALLENGE_ID = ChallengesManager.START_CHALLENGE_ID;
                     Menu_CreateNewGame.CHALLENGE_MODE_NG = ChallengesManager.STARTED_CHALLENGE_ID;
                  } else {
                     toastM.addM(lang.get("Scenario") + " " + lang.get("NotFound"));
                  }
               } catch (Exception var11) {
               }
               break;
            case REMOVE_PLAYER:
               if (core.getPlayersSize() > 1) {
                  int pTID = PLAYER_TURN_ID;
                  core.removePlayer(PLAYER_TURN_ID);
                  if (pTID > 0) {
                     PLAYER_TURN_ID = pTID - 1;
                     gameAction.loadActivePlayerData();
                  } else {
                     gameAction.loadActivePlayerData();
                  }
               }

               return;
            case BECOME_VASSAL:
               if (Menu_InGame_BecomeVassal.iOnCivID > 0
                  && Menu_InGame_BecomeVassal.iOnCivID < core.getCivsSize()
                  && Menu_InGame_BecomeVassal.iOnCivID != core.getPlayer(PLAYER_TURN_ID).getCivId()) {
                  if (core.getCiv(Menu_InGame_BecomeVassal.iOnCivID).getIsPlayer()) {
                     core.getCiv(Menu_InGame_BecomeVassal.iOnCivID)
                        .getCivDiploGD()
                        .messageBox
                        .addMessage(new Message_BecomeVassal(core.getPlayer(PLAYER_TURN_ID).getCivId(), Menu_InGame_BecomeVassal.iOnCivID));
                     menus.rebuildMenu_InGame_InfoboxSmallFlags(
                        lang.get("AskToBecomeAVassal") + ": " + lang.get("Sent") + "!",
                        GameCalendar.getCurrDate(),
                        Images.infoDiplomacy,
                        Menu_InGame_BecomeVassal.iOnCivID,
                        core.getPlayer(PLAYER_TURN_ID).getCivId()
                     );
                  } else {
                     core.getCiv(core.getPlayer(PLAYER_TURN_ID).getCivId()).setPuppetOfCivId(Menu_InGame_BecomeVassal.iOnCivID);
                     menus.rebuildMenu_InGame_InfoboxSmallFlags(
                        lang.get("VassalStatusConfirmed") + ": " + core.getCiv(core.getPlayer(PLAYER_TURN_ID).getCivId()).getCivName(),
                        GameCalendar.getCurrDate(),
                        Images.infoDiplomacy,
                        Menu_InGame_BecomeVassal.iOnCivID,
                        core.getPlayer(PLAYER_TURN_ID).getCivId()
                     );
                  }
               }

               menus.setVisibleInGame_MessageView(false);
               Menu_InGame_Options.clickBack();
               return;
            case SAVE_THE_GAME_AS_NEW:
               SaveGameManager.saveTag = null;
               SaveGameManager.saveRequest = true;
               toastM.addM(lang.get("GameWillBeSavedInNextTurn"), COLOR_TEXT_NUM_OF_PROVINCES);
               toastM.setTimeInView(4500);
               menus.rebuildMenu_InGame_Infobox(lang.get("GameWillBeSavedInNextTurn"), GameCalendar.getCurrDate(), Images.infoDiplomacy);
               menus.setVisible_Menu_InGame_CurrentWars(true);
               Menu_InGame_Options.clickBack();
               return;
            case ALL_NOT_SAVED_PROGRESS_WILL_BE_LOST:
               core.setActiveProvID(-1);
               RANDOM_FILL = false;
               RANDOM_PLACEMENT = false;
               PLAYER_TURN_ID = 0;
               core.getPlayer(0).initMetProvince(true);
               Menu_LoadScenario.editor = false;
               Menu_LoadScenario.goToView = null;
               Menu_LoadScenario.loadActionEND = 2;
               menus.setMenuIDWithoutAnim(View.eLOAD_SCENARIO);
               return;
            case ALL_NOT_SAVED_PROGRESS_WILL_BE_LOST2:
               Menu_Games.clickRandomGame();
               return;
            case AGE_OF_CIVILIZATIONS_MENU:
               Menu_Games.clickRandomGame();
               return;
            case GO_TO_WIKI:
               wikiInforLink(EDITOR_ACTIVE_GAMEDATA_TAG);
               return;
            case GO_TO_WIKI_SCENARIO:
               try {
                  Gdx.net.openURI("https://en.wikipedia.org/wiki/" + EDITOR_ACTIVE_GAMEDATA_TAG);
               } catch (GdxRuntimeException ex) {
                  toastM.addM(lang.get("NoData"));
               }

               return;
            case GO_TO_LINK:
               try {
                  Gdx.net.openURI(GO_TO_LINK);
               } catch (GdxRuntimeException ex) {
                  toastM.addM(lang.get("NoData"));
               }

               return;
            case RELEASE_A_VASSAL:
               try {
                  List<Integer> tempProvinces = new ArrayList<>();

                  for (int i = 0; i < core.getProvSelected().getProvSize(); i++) {
                     tempProvinces.add(core.getProvSelected().getProv(i));
                  }

                  int nVassalID = core.releaseVassal(
                     createVassalData.sCivTag, tempProvinces, createVassalData.iCapitalProvinceID, core.getPlayer(PLAYER_TURN_ID).getCivId(), false
                  );
                  if (nVassalID >= 0) {
                     menus.rebuildMenu_InGame_VassalReleased(nVassalID);
                  }

                  if (createVassalData.playAsVassal) {
                     int nCivID = core.getPlayer(PLAYER_TURN_ID).getCivId();
                     core.getCiv(core.getPlayer(PLAYER_TURN_ID).getCivId()).setIsPlayer(false);

                     for (int i = 1; i < core.getCivsSize(); i++) {
                        if (core.getCiv(i).getCivTag().equals(createVassalData.sCivTag)) {
                           nCivID = i;
                           break;
                        }
                     }

                     core.getPlayer(PLAYER_TURN_ID).setCivId(nCivID);
                     core.getCiv(core.getPlayer(PLAYER_TURN_ID).getCivId()).setIsPlayer(true);
                     core.getPlayer(PLAYER_TURN_ID).loadPlayersFlag();
                     menus.updateInGameTopAll(core.getPlayer(PLAYER_TURN_ID).getCivId());
                  }

                  gameAction.buildFogOfWar(PLAYER_TURN_ID);
                  brushMode = false;
                  menus.setMenuID(View.eINGAME);
                  RenderProvince.updateDrawProvinces();
                  map.getMpB().updateWorldMap_Shaders();
                  createVassalData.dispose();
                  createVassalData = null;
                  mapModesManager.setActiveMapModeID(core.getPlayer(PLAYER_TURN_ID).iACTIVE_VIEW_MODE);
                  menus.updateInGameTopAll(core.getPlayer(PLAYER_TURN_ID).getCivId());
                  menus.setVisible_Menu_InGame_CurrentWars(true);
                  if (menus.getVisibleInGame_Tribute()) {
                     menus.rebuildInGame_Tribute();
                  }

                  return;
               } catch (Exception var19) {
                  mapModesManager.setActiveMapModeID(core.getPlayer(PLAYER_TURN_ID).iACTIVE_VIEW_MODE);
                  menus.updateInGameTopAll(core.getPlayer(PLAYER_TURN_ID).getCivId());
                  return;
               }
            case ADD_PLAYER:
               try {
                  int civID = getActiveCivInfoId();
                  if (civID > 0) {
                     if (SPECTATOR_MODE) {
                        SPECTATOR_MODE = false;
                        if (core.getPlayersSize() == 1) {
                           core.removePlayer(0);
                        }
                     }

                     core.addPlayer(civID);
                     gameAction.buildFogOfWar(core.getPlayersSize() - 1);
                     if (FOG_OF_WAR == 2) {
                        core.getPlayer(core.getPlayersSize() - 1).buildMetProvsAndCivs();
                     }

                     core.getPlayer(core.getPlayersSize() - 1).loadPlayersFlag();
                     toastM.addM(lang.get("Added") + ": " + core.getCiv(civID).getCivName());
                  }

                  return;
               } catch (Exception ex) {
                  exceptionStack(ex);
                  break;
               }
            case JOIN_TO_HRE:
               try {
                  int civID = getActiveCivInfoId();
                  if (!(core.getCiv(civID).getRelationD(core.getPlayer(PLAYER_TURN_ID).getCivId()) >= GameValues.gvHre.REQUIRED_RELATION_JOIN)) {
                     menus.rebuildMenu_InGame_Infobox(
                        lang.get("JoinAlliance") + ": " + lang.get("RequiredRelations") + ": " + GameValues.gvHre.REQUIRED_RELATION_JOIN,
                        GameCalendar.getCurrDate(),
                        Images.infoDiplomacy
                     );
                     toastM.addM(
                        lang.get("JoinAlliance") + ": " + lang.get("RequiredRelations") + ": " + GameValues.gvHre.REQUIRED_RELATION_JOIN, COLOR_NEGATIVE_1
                     );
                  } else if (core.getCiv(civID).getReligionID() != core.getCiv(core.getPlayer(PLAYER_TURN_ID).getCivId()).getReligionID()) {
                     menus.rebuildMenu_InGame_Infobox(
                        lang.get("Required")
                           + ": "
                           + lang.get("Religion")
                           + ": "
                           + lang.get(religionManager.getReligion(core.getCiv(civID).getReligionID()).getName()),
                        GameCalendar.getCurrDate(),
                        Images.infoDiplomacy
                     );
                     toastM.addM(
                        lang.get("Required")
                           + ": "
                           + lang.get("Religion")
                           + ": "
                           + lang.get(religionManager.getReligion(core.getCiv(civID).getReligionID()).getName()),
                        COLOR_NEGATIVE_1
                     );
                  } else {
                     hreMgr.getHRE().addPrince(core.getPlayer(PLAYER_TURN_ID).getCivId());

                     for (int a = 0; a < core.getCiv(core.getPlayer(PLAYER_TURN_ID).getCivId()).getNumOfProvs(); a++) {
                        hreMgr.getHRE().addPrince(core.getCiv(core.getPlayer(PLAYER_TURN_ID).getCivId()).getProvID(a));
                     }

                     menus.rebuildMenu_InGame_Infobox(
                        lang.get("Accepted") + ": " + core.getCiv(core.getPlayer(PLAYER_TURN_ID).getCivId()).getCivName(),
                        GameCalendar.getCurrDate(),
                        Images.infoDiplomacy
                     );
                     toastM.addM(lang.get("Accepted"), COLOR_POSITIVE);
                  }
               } catch (Exception var20) {
               }

               return;
            case SHUFFLE_CIVILIZATIONS:
               core.shuffleCivilizations();
               menus.setVisible_CreateNewGame_Options(false);
               menus.setVisible_CreateNewGame_AddCiv(false);
               menus.setVisible_CreateNewGame_AddCiv_Gov(false);
               return;
            case GENERATE_SUGGESTED_OWNERS:
               menus.setMenuID(View.eLOAD_GENERATE_SUGGESTED_OWNERS);
               return;
            case GENERATE_PRE_DEFINED_BORDERS:
               menus.setMenuID(View.eLOAD_GENERATE_PRE_DEFINED_BORDERS);
               return;
            case GENERATE_SEA_ROUTES:
               core.deleteSeaPaths();
               core.buildSeaPaths();
               toastM.addM(lang.get("Done"));
               return;
            case MAP_EDITOR_WASTELAND_MAPS_WORLD_FILL:
               int tempWasteland = 0;
               int tempPlayable = 0;

               for (int i = 0; i < core.getProvinSize(); i++) {
                  if (core.getProv(i).getWastelandLvl() >= 0) {
                     tempWasteland++;
                  } else {
                     tempPlayable++;
                  }
               }

               if (tempWasteland > tempPlayable) {
                  for (int i = 0; i < core.getProvinSize(); i++) {
                     if (!core.getProv(i).getSeaProv()) {
                        core.getProv(i).setWastelandLvl(-1);
                     }
                  }
               } else {
                  for (int i = 0; i < core.getProvinSize(); i++) {
                     if (!core.getProv(i).getSeaProv()) {
                        core.getProv(i).setWastelandLvl(0);
                     }
                  }

                  core.buildWastelandLevels();
               }

               toastM.addM(lang.get("Done"));
               return;
            case DELETE_SAVED_GAME:
               SaveGameManager.deleteSavedGame(MANAGE_DIPLOMACY_CUSTOMIZE_ALLIANCE_ID);
               menus.setMenuID(View.eLOADGAME);
               return;
            case MAP_EDITOR_SEA_ARMY_BOXES_REMOVE:
               core.getProv(MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV1).getProvinceArmyBoxes().remove(MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV2);
               toastM.addM(lang.get("Removed"));
               menus.setMenuIDWithoutAnim(View.eMAP_EDITOR_ARMY_SEA_BOXES_EDIT);
               return;
            case REMOVE_PRINCE:
               toastM.addM(
                  lang.get("Removed") + ": " + core.getCiv(hreMgr.getHRE().getPrince(MANAGE_DIPLOMACY_CUSTOMIZE_ALLIANCE_ID)).getCivName(), COLOR_HOVER_TITLE
               );
               hreMgr.getHRE().removePrince(hreMgr.getHRE().getPrince(MANAGE_DIPLOMACY_CUSTOMIZE_ALLIANCE_ID));
               menus.rebuildCreateScenario_HolyRomanEmpire_Princes();
               return;
            case CONVERT_ARMY_POSITION_TO_ANOTHER_SCALE:
               core.convertProvincesArmyPositionToAnotherScale(MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV2);
               menus.setMenuID(View.eMAP_EDITOR_ARMY_POSITION);
               menus.setBackAnimation(true);
               editorManager.setInUse(Editors.eSHIFT_ARMY);
               return;
            case CONVERT_PORT_POSITION_TO_ANOTHER_SCALE:
               core.convertProvincesPortPositionToAnotherScale(MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV2);
               menus.setMenuID(View.eMAP_EDITOR_PORT_POSITION);
               menus.setBackAnimation(true);
               editorManager.setInUse(Editors.eSHIFT_PORT);
               return;
            case MANAGE_DIPLOMACY_REMOVE_CIVILIZATION_FROM_ALLIANCE:
               if (MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV1 > 0) {
                  core.getCiv(MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV1).setAlliance(0);
                  core.getAlliance(MANAGE_DIPLOMACY_CUSTOMIZE_ALLIANCE_ID).removeCivilization(MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV1);
                  menus.setMenuIDWithoutAnim(View.eCUSTOMIZE_ALLIANCE);
               }
               break;
            case REMOVE_CITY:
               try {
                  if (FileManager.IS_MAC) {
                     Gdx.files.external("map/" + map.getFileActiveMapPath() + "data/" + "cities/" + EDITOR_ACTIVE_GAMEDATA_TAG).delete();
                  } else {
                     Gdx.files.local("map/" + map.getFileActiveMapPath() + "data/" + "cities/" + EDITOR_ACTIVE_GAMEDATA_TAG).delete();
                  }
               } catch (Exception var8) {
               }

               try {
                  FileHandle file = FileManager.loadFile("map/" + map.getFileActiveMapPath() + "data/" + "cities/" + "Age_of_Civilizations");
                  String tempTags = file.readString();
                  String[] tSplited = tempTags.split(";");
                  if (tSplited.length <= 1) {
                     if (FileManager.IS_MAC) {
                        Gdx.files.external("map/" + map.getFileActiveMapPath() + "data/" + "cities/" + "Age_of_Civilizations").delete();
                     } else {
                        Gdx.files.local("map/" + map.getFileActiveMapPath() + "data/" + "cities/" + "Age_of_Civilizations").delete();
                     }
                  } else {
                     FileHandle fileSave;
                     if (FileManager.IS_MAC) {
                        fileSave = Gdx.files.external("map/" + map.getFileActiveMapPath() + "data/" + "cities/" + "Age_of_Civilizations");
                     } else {
                        fileSave = Gdx.files.local("map/" + map.getFileActiveMapPath() + "data/" + "cities/" + "Age_of_Civilizations");
                     }

                     fileSave.writeString("", false);
                     int i = 0;

                     for (int iSize = tSplited.length; i < iSize; i++) {
                        if (!tSplited[i].equals(EDITOR_ACTIVE_GAMEDATA_TAG)) {
                           fileSave.writeString(tSplited[i] + ";", true);
                        }
                     }
                  }
               } catch (GdxRuntimeException ex) {
                  if (LOGs) {
                     exceptionStack(ex);
                  }
               }

               menus.setMenuID(View.eEDITOR_CITIES);
               return;
         }
      } catch (Exception ex) {
         exceptionStack(ex);
      }
   }

   public static final void dialog_False() {
      ME_Hover_v2.resetAnimation();
      switch (dialogType) {
         case ABADON:
            menus.setVisibleInGame_SendMessage(false);
            return;
         case CONTINUE_AFTER_END_GAME:
            if (TimelapseManager.PAUSE) {
               timelapseManager.pauseUnpause();
            }

            return;
      }
   }

   public static final void updateCreateScenario_Civilizations() {
      if (core.getActiveProvID() >= 0) {
         if (core.getProv(core.getActiveProvID()).getSeaProv() || core.getProv(core.getActiveProvID()).getWastelandLvl() >= 0) {
            menus.getCreateScenario_Civilizations().getMenuElem(3).setClickable(false);
            menus.getCreateScenario_Civilizations().getMenuElem(4).setClickable(false);
            menus.getCreateScenario_Civilizations().getMenuElem(5).setClickable(false);
            menus.getCreateScenario_Civilizations().getMenuElem(6).setClickable(false);
            menus.setVisible_CreateScenario_Civilizations_Suggest(false);
            menus.setVisible_CreateScenario_Civilizations_Ideologies(false);
         } else if (core.getProv(core.getActiveProvID()).getCivId() > 0) {
            if (core.getProv(core.getActiveProvID()).isCapital()) {
               menus.getCreateScenario_Civilizations().getMenuElem(3).setVisibleE(true);
               menus.getCreateScenario_Civilizations().getMenuElem(3).setClickable(false);
               menus.getCreateScenario_Civilizations().getMenuElem(4).setVisibleE(true);
               menus.getCreateScenario_Civilizations().getMenuElem(4).setClickable(true);
               menus.getCreateScenario_Civilizations().getMenuElem(5).setVisibleE(true);
               menus.getCreateScenario_Civilizations().getMenuElem(5).setClickable(false);
               menus.getCreateScenario_Civilizations().getMenuElem(6).setVisibleE(true);
               menus.getCreateScenario_Civilizations().getMenuElem(6).setClickable(true);
               menus.setVisible_CreateScenario_Civilizations_Suggest(false);
               menus.rebuildCreateScenario_Civilizations_Ideologies();
            } else {
               menus.getCreateScenario_Civilizations().getMenuElem(3).setVisibleE(true);
               menus.getCreateScenario_Civilizations().getMenuElem(3).setClickable(true);
               menus.getCreateScenario_Civilizations().getMenuElem(4).setVisibleE(true);
               menus.getCreateScenario_Civilizations().getMenuElem(4).setClickable(true);
               menus.getCreateScenario_Civilizations().getMenuElem(5).setVisibleE(true);
               menus.getCreateScenario_Civilizations().getMenuElem(5).setClickable(true);
               menus.getCreateScenario_Civilizations().getMenuElem(6).setVisibleE(true);
               menus.getCreateScenario_Civilizations().getMenuElem(6).setClickable(true);
               menus.setVisible_CreateScenario_Civilizations_Ideologies(false);
               menus.rebuildCreateScenario_Civilizations_Suggest();
            }
         } else {
            menus.getCreateScenario_Civilizations().getMenuElem(3).setVisibleE(true);
            menus.getCreateScenario_Civilizations().getMenuElem(3).setClickable(true);
            menus.getCreateScenario_Civilizations().getMenuElem(4).setVisibleE(true);
            menus.getCreateScenario_Civilizations().getMenuElem(4).setClickable(false);
            menus.getCreateScenario_Civilizations().getMenuElem(5).setVisibleE(true);
            menus.getCreateScenario_Civilizations().getMenuElem(5).setClickable(false);
            menus.getCreateScenario_Civilizations().getMenuElem(6).setVisibleE(true);
            menus.getCreateScenario_Civilizations().getMenuElem(6).setClickable(false);
            menus.setVisible_CreateScenario_Civilizations_Ideologies(false);
            menus.rebuildCreateScenario_Civilizations_Suggest();
         }
      } else {
         menus.getCreateScenario_Civilizations().getMenuElem(3).setVisibleE(false);
         menus.getCreateScenario_Civilizations().getMenuElem(4).setVisibleE(false);
         menus.getCreateScenario_Civilizations().getMenuElem(5).setVisibleE(false);
         menus.getCreateScenario_Civilizations().getMenuElem(6).setVisibleE(false);
         menus.setVisible_CreateScenario_Civilizations_Suggest(false);
         menus.setVisible_CreateScenario_Civilizations_Ideologies(false);
      }
   }

   public static final String getAlliances_Random_Names_All_BundleID(Alliances_Names_GameData nEditorAlliancesNames_GameData, int iID) {
      String output = "";

      for (int i = 0; i < nEditorAlliancesNames_GameData.getBundle(iID).getWordsSize(); i++) {
         output = output
            + nEditorAlliancesNames_GameData.getBundle(iID).getWord(i)
            + (i < nEditorAlliancesNames_GameData.getBundle(iID).getWordsSize() - 1 ? ", " : "");
      }

      return output;
   }

   public static final String getRandomAllianceName(Alliances_Names_GameData nEditorAlliancesNames_GameData) {
      String output = "";

      try {
         for (int i = 0; i < nEditorAlliancesNames_GameData.getSize(); i++) {
            output = output
               + nEditorAlliancesNames_GameData.getBundle(i).getWord(oR.nextInt(nEditorAlliancesNames_GameData.getBundle(i).getWordsSize()))
               + (i < nEditorAlliancesNames_GameData.getSize() - 1 ? " " : "");
         }
      } catch (IllegalArgumentException ex) {
         if (LOGs) {
            exceptionStack(ex);
         }
      }

      return output;
   }

   public static final void loadRandomAlliancesNames() {
      lRandomAlliancesNamesPackagesTags = new ArrayList<>();

      try {
         FileHandle fileList = FileManager.loadFile("game/alliance_names/Age_of_Civilizations.json");
         String fileContent = fileList.readString();
         Json json = new Json();
         json.setElementType(CFG.ConfigAlliancesData.class, "Data_Random_Alliance_Names", CFG.Data_Random_Alliance_Names.class);
         new CFG.ConfigAlliancesData();
         CFG.ConfigAlliancesData data = json.fromJson(CFG.ConfigAlliancesData.class, fileContent);

         for (Object e : data.Data_Random_Alliance_Names) {
            CFG.Data_Random_Alliance_Names tempData = (CFG.Data_Random_Alliance_Names)e;
            if (tempData.Enabled) {
               lRandomAlliancesNamesPackagesTags.add(tempData.Tag);
            }
         }
      } catch (GdxRuntimeException ex) {
         if (LOGs) {
            exceptionStack(ex);
         }
      }
   }

   public static final boolean isIOS() {
      return Gdx.app.getType() == ApplicationType.iOS;
   }

   public static final boolean getIsDesktop() {
      return Gdx.app.getType() == ApplicationType.Desktop;
   }

   public static final String getRandomAllianceName(int inc) {
      if (inc++ > 100) {
         return "";
      }

      try {
         FileHandle file = FileManager.loadFile(
            "game/alliance_names/" + lRandomAlliancesNamesPackagesTags.get(oR.nextInt(lRandomAlliancesNamesPackagesTags.size()))
         );
         Alliances_Names_GameData tempGameData = (Alliances_Names_GameData)deserialize(file.readBytes());
         String output = "";

         for (int i = 0; i < tempGameData.getSize(); i++) {
            output = output
               + tempGameData.getBundle(i).getWord(oR.nextInt(tempGameData.getBundle(i).getWordsSize()))
               + (i == tempGameData.getSize() - 1 ? "" : " ");
         }

         for (int i = 0; i < core.getAlliancesSize(); i++) {
            if (core.getAlliance(i).getAllianceName().equals(output)) {
               return getRandomAllianceName(inc);
            }
         }

         return output;
      } catch (Exception ex) {
         exceptionStack(ex);
         return "";
      }
   }

   public static final int gCARR(int nProvinceID) {
      return GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT
         - (
            core.getProv(nProvinceID).getLvlOfArmoury() > 0
               ? GameValues.gvBuildingArmoury.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT_REDUCTION * core.getProv(nProvinceID).getLvlOfArmoury()
               : 0
         );
   }

   public static void mvTFL(int fromProvID, int byCivID, int toCivID) {
      try {
         if (core.getProv(fromProvID).getArmyCivID1(byCivID) <= 0) {
            toastM.addM(lang.get("Army") + ": 0", COLOR_NEGATIVE_2);
            return;
         }

         List<Integer> fPrv = new ArrayList<>();
         Civilization toCiv = core.getCiv(toCivID);

         for (int i = toCiv.lFrontLines.size() - 1; i >= 0; i--) {
            if (byCivID == toCiv.lFrontLines.get(i).iWithCivID) {
               for (int b = core.getCiv(byCivID).lFrontLines.size() - 1; b >= 0; b--) {
                  if (core.getCiv(byCivID).lFrontLines.get(b).iWithCivID == toCivID) {
                     for (int c = core.getCiv(byCivID).lFrontLines.get(b).lProvinces.size() - 1; c >= 0; c--) {
                        if (!fPrv.contains(core.getCiv(byCivID).lFrontLines.get(b).lProvinces.get(c))) {
                           fPrv.add(core.getCiv(byCivID).lFrontLines.get(b).lProvinces.get(c));
                        }
                     }
                  }
               }
            } else if (byCivID == core.getCiv(toCiv.lFrontLines.get(i).iWithCivID).getPuppetOfCiv()) {
               for (int b = core.getCiv(toCiv.lFrontLines.get(i).iWithCivID).lFrontLines.size() - 1; b >= 0; b--) {
                  if (core.getCiv(toCiv.lFrontLines.get(i).iWithCivID).lFrontLines.get(b).iWithCivID == toCivID) {
                     for (int c = core.getCiv(toCiv.lFrontLines.get(i).iWithCivID).lFrontLines.get(b).lProvinces.size() - 1; c >= 0; c--) {
                        if (!fPrv.contains(core.getCiv(toCiv.lFrontLines.get(i).iWithCivID).lFrontLines.get(b).lProvinces.get(c))) {
                           fPrv.add(core.getCiv(toCiv.lFrontLines.get(i).iWithCivID).lFrontLines.get(b).lProvinces.get(c));
                        }
                     }
                  }
               }
            }
         }

         if (fPrv.isEmpty()) {
            toastM.addM(lang.get("MoveToFrontLine") + ": " + lang.get("Provinces") + ": 0", COLOR_NEGATIVE_2);
         } else {
            int armyPerMove = core.getProv(fromProvID).getArmyCivID1(byCivID) / fPrv.size();
            if (armyPerMove <= 0) {
               toastM.addM(lang.get("Army") + ": 0", COLOR_NEGATIVE_2);
               return;
            }

            for (int a = fPrv.size() - 1; a >= 0; a--) {
               if (a == 0) {
                  armyPerMove = core.getProv(fromProvID).getArmyCivID1(byCivID);
               }

               RegroupArmy nRegroup = new RegroupArmy(byCivID, fromProvID, fPrv.get(a));
               if (nRegroup.getRouteSize() == 1) {
                  gameAction.moveArmyAction(fromProvID, fPrv.get(a), armyPerMove, byCivID, true, true);
               } else if (nRegroup.getRouteSize() > 0 && gameAction.moveArmyAction(fromProvID, nRegroup.getRoute(0), armyPerMove, byCivID, true, true)) {
                  nRegroup.setFromProvinceID(nRegroup.getRoute(0));
                  nRegroup.removeRoute(0);
                  nRegroup.setNumOfUnits(armyPerMove);
                  core.getCiv(core.getPlayer(PLAYER_TURN_ID).getCivId()).addRegroupArmy(nRegroup);
               }
            }

            menus.updateInGameTopAll(core.getPlayer(PLAYER_TURN_ID).getCivId());
         }
      } catch (Exception ex) {
         exceptionStack(ex);
      }
   }

   public static final void editorServiceRibbon_Colors_Add() {
      if (editorServiceRibbon_Colors.size() == 0) {
         editorServiceRibbon_Colors.add(new Color(0.9843137F, 0.015686275F, 0.0F, 1.0F));
      } else if (editorServiceRibbon_Colors.size() == 1) {
         editorServiceRibbon_Colors.add(new Color(1.0F, 1.0F, 1.0F, 1.0F));
      } else if (editorServiceRibbon_Colors.size() == 2) {
         editorServiceRibbon_Colors.add(new Color(0.15294118F, 0.3019608F, 0.60784316F, 1.0F));
      } else if (editorServiceRibbon_Colors.size() == 3) {
         editorServiceRibbon_Colors.add(new Color(0.08627451F, 0.14901961F, 0.4509804F, 1.0F));
      } else {
         editorServiceRibbon_Colors.add(getRandomColor());
      }
   }

   public static String getLukaszJakowski() {
      return loadedRobotoFont ? "Łukasz Jakowski" : "Lukasz Jakowski";
   }

   public static String getLukaszJakowskiGames() {
      return loadedRobotoFont ? "Łukasz Jakowski Games" : "Lukasz Jakowski Games";
   }

   public static final boolean isAndroid() {
      return Gdx.app.getType() == ApplicationType.Android || Gdx.app.getType() == ApplicationType.iOS;
   }

   public static String gLI() {
      return lRBF ? jsi : jsiw;
   }

   public static String gLG() {
      return lRBF ? jsig : jsigw;
   }

   public static final String getCityLevelName(int iLevel) {
      switch (iLevel) {
         case 0:
            return lang.get("Capital");
         case 1:
            return lang.get("City");
         case 2:
            return lang.get("Town");
         case 3:
            return lang.get("Village");
         case 4:
            return lang.get("Hamlet");
         default:
            return lang.get("Hamlet");
      }
   }

   public static String getAoHDE() {
      return "Age of History 2: Definitive Edition";
   }

   public static final int getEditorCityLevel(int nLevel) {
      switch (nLevel) {
         case 0:
            return Images.city;
         case 1:
            return Images.city2;
         case 2:
            return Images.city3;
         case 3:
            return Images.city4;
         case 4:
            return Images.city5;
         default:
            return Images.city2;
      }
   }

   public static final int getCityLevel_Population(float nMax, int nProvincePop, int nCityID) {
      if (nProvincePop / nMax >= 0.85F + 0.2F * nCityID) {
         return Images.city2;
      } else if (nProvincePop / nMax >= 0.55F + 0.2F * nCityID) {
         return Images.city3;
      } else {
         return nProvincePop / nMax >= 0.325F + 0.2F * nCityID ? Images.city4 : Images.city5;
      }
   }

   public static final int getEditorCityLevel_Ref(int nLevel) {
      if (nLevel == Images.city) {
         return 0;
      } else if (nLevel == Images.city2) {
         return 1;
      } else if (nLevel == Images.city3) {
         return 2;
      } else if (nLevel == Images.city4) {
         return 3;
      } else {
         return nLevel == Images.city5 ? 4 : 2;
      }
   }

   public static String getOpinion_String(int iOpinion) {
      if (iOpinion <= GameValues.gvDiplomacy.RELATION_AT_WAR) {
         return "";
      } else if (iOpinion < GameValues.gvDiplomacy.DIPLOMACY_RELATION_UNFAVORABLE) {
         return lang.get("Unfavorable");
      } else if (iOpinion < GameValues.gvDiplomacy.DIPLOMACY_RELATION_STRAINED) {
         return lang.get("Strained");
      } else if (iOpinion < GameValues.gvDiplomacy.DIPLOMACY_RELATION_DETACHED) {
         return lang.get("Detached");
      } else if (iOpinion < GameValues.gvDiplomacy.DIPLOMACY_RELATION_NEUTRAL) {
         return lang.get("Neutral");
      } else if (iOpinion < GameValues.gvDiplomacy.DIPLOMACY_RELATION_WARM) {
         return lang.get("Warm");
      } else {
         return iOpinion < GameValues.gvDiplomacy.DIPLOMACY_RELATION_COOPERATIVE ? lang.get("Cooperative") : lang.get("Supportive");
      }
   }

   public static class ConfigAlliancesData {
      public String Age_of_Civilizations;
      public ArrayList Data_Random_Alliance_Names;
   }

   public static class ConfigScenarioInfo {
      public String Age_of_Civilizations;
      public ArrayList Data_Scenario_Info;
   }

   public static class Data_Random_Alliance_Names {
      public String Tag;
      public boolean Enabled;
   }

   public static class Data_Scenario_Info {
      public String Name;
      public String Author;
      public String Wiki;
      public int Civs;
      public int Age;
      public int Year;
      public int Month;
      public int Day;
   }

   public enum FlagEditorMode {
      PENCIL,
      PAINT_BUCKET;
   }

   public interface Keyboard_Action {
      void action();
   }

   public interface Keyboard_Action_Write {
      void action(String var1);
   }

   public static class TopBox {
      public int iFlagX;
      public int iFlagY;
      public int iCircleShift;
      public int iCircleShiftY;
      public int topBarPaddingRight;
      public int topFlagBGPaddingButtons;
      public int leftExtraViewPadding;
   }
}
