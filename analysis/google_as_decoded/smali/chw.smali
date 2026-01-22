.class public final Lchw;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field public static final a:Lj$/time/Duration;

.field public static final b:Lj$/time/Duration;

.field public static final c:D

.field public static final d:Llgy;


# direct methods
.method static constructor <clinit>()V
    .locals 13

    .line 1
    const-wide/16 v0, 0x14

    .line 2
    .line 3
    invoke-static {v0, v1}, Lj$/time/Duration;->ofSeconds(J)Lj$/time/Duration;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lchw;->a:Lj$/time/Duration;

    .line 8
    .line 9
    const-wide/16 v0, 0x2

    .line 10
    .line 11
    invoke-static {v0, v1}, Lj$/time/Duration;->ofSeconds(J)Lj$/time/Duration;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lchw;->b:Lj$/time/Duration;

    .line 16
    .line 17
    const-wide/high16 v0, 0x3fa0000000000000L    # 0.03125

    .line 18
    .line 19
    sput-wide v0, Lchw;->c:D

    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    const/4 v0, 0x1

    .line 27
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 28
    .line 29
    .line 30
    move-result-object v12

    .line 31
    const-string v1, "captions_settings_profanity_switch_key"

    .line 32
    .line 33
    const-string v3, "captions_settings_sound_labels_switch_key"

    .line 34
    .line 35
    const-string v5, "captions_settings_lang_id_switch_key"

    .line 36
    .line 37
    const-string v7, "captions_settings_ec_effects_switch_key"

    .line 38
    .line 39
    const-string v9, "captions_settings_emotion_intensity_switch_key"

    .line 40
    .line 41
    const-string v11, "captions_settings_background_transparency_switch_key"

    .line 42
    .line 43
    move-object v4, v12

    .line 44
    move-object v6, v12

    .line 45
    move-object v8, v12

    .line 46
    move-object v10, v12

    .line 47
    invoke-static/range {v1 .. v12}, Llgy;->n(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Llgy;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    sput-object v0, Lchw;->d:Llgy;

    .line 52
    .line 53
    return-void
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method
