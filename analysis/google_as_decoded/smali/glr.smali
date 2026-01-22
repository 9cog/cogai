.class public final Lglr;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lmaa;


# instance fields
.field final synthetic a:Ljnl;

.field final synthetic b:Lglx;


# direct methods
.method public constructor <init>(Lglx;Ljnl;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lglr;->a:Ljnl;

    .line 2
    .line 3
    iput-object p1, p0, Lglr;->b:Lglx;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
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
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
.end method


# virtual methods
.method public final a(Ljava/lang/Throwable;)V
    .locals 7

    .line 1
    iget-object p0, p0, Lglr;->b:Lglx;

    .line 2
    .line 3
    iget-object p0, p0, Lglx;->a:Llph;

    .line 4
    .line 5
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v3, "onFailure"

    .line 10
    .line 11
    const/16 v4, 0x96

    .line 12
    .line 13
    const-string v1, "#onActive failed for BackgroundDownloadCondition."

    .line 14
    .line 15
    const-string v2, "com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/data/SettingsViewModel$1"

    .line 16
    .line 17
    const-string v5, "SettingsViewModel.java"

    .line 18
    .line 19
    move-object v6, p1

    .line 20
    invoke-static/range {v0 .. v6}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 21
    .line 22
    .line 23
    return-void
    .line 24
    .line 25
.end method

.method public final bridge synthetic b(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lgko;

    .line 2
    .line 3
    iget-object p1, p0, Lglr;->b:Lglx;

    .line 4
    .line 5
    iget-object p1, p1, Lglx;->c:Lj$/util/Optional;

    .line 6
    .line 7
    invoke-virtual {p1}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Labl;

    .line 12
    .line 13
    iget-object p0, p0, Lglr;->a:Ljnl;

    .line 14
    .line 15
    invoke-virtual {p1, p0}, Labl;->i(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    return-void
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method
