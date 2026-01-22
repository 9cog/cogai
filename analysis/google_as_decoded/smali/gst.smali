.class public final synthetic Lgst;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/util/function/Consumer;


# instance fields
.field public final synthetic a:Lgsx;


# direct methods
.method public synthetic constructor <init>(Lgsx;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lgst;->a:Lgsx;

    .line 5
    .line 6
    return-void
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget-object p0, p0, Lgst;->a:Lgsx;

    .line 2
    .line 3
    check-cast p1, Lgsf;

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Lgsx;->ag:Z

    .line 7
    .line 8
    iget-object p0, p0, Lgsx;->c:Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->t:Lj$/util/Optional;

    .line 11
    .line 12
    invoke-virtual {v1}, Lj$/util/Optional;->isPresent()Z

    .line 13
    .line 14
    .line 15
    iget-object v1, p0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->t:Lj$/util/Optional;

    .line 16
    .line 17
    invoke-virtual {v1}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-interface {v1}, Lcji;->U()Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    invoke-static {p1, v1}, Lgsn;->aw(Lgsf;Z)Lgsn;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    new-instance v1, Lgtu;

    .line 30
    .line 31
    invoke-direct {v1, p0, v0}, Lgtu;-><init>(Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;I)V

    .line 32
    .line 33
    .line 34
    const v0, 0x7f13024b

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1, v0, v1}, Lgsn;->az(ILjava/util/function/Consumer;)V

    .line 38
    .line 39
    .line 40
    new-instance v0, Lgtu;

    .line 41
    .line 42
    const/4 v1, 0x0

    .line 43
    invoke-direct {v0, p0, v1}, Lgtu;-><init>(Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;I)V

    .line 44
    .line 45
    .line 46
    const v1, 0x7f13024d

    .line 47
    .line 48
    .line 49
    invoke-virtual {p1, v1, v0}, Lgsn;->aA(ILjava/util/function/Consumer;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p1, p0}, Lgsn;->aB(Lah;)V

    .line 53
    .line 54
    .line 55
    return-void
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method

.method public final synthetic andThen(Ljava/util/function/Consumer;)Ljava/util/function/Consumer;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lj$/util/function/Consumer$-CC;->$default$andThen(Ljava/util/function/Consumer;Ljava/util/function/Consumer;)Ljava/util/function/Consumer;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method
