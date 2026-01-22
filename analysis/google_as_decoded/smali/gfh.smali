.class public final Lgfh;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;


# static fields
.field private static final a:Llph;


# instance fields
.field private final b:Ljava/util/Set;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lfly;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lgfh;->a:Llph;

    .line 4
    .line 5
    return-void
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
.end method

.method public constructor <init>(Ljava/util/Set;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lgfh;->b:Ljava/util/Set;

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
.method public final a(Landroid/content/SharedPreferences;)V
    .locals 6

    .line 1
    iget-object p0, p0, Lgfh;->b:Ljava/util/Set;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lekz;

    .line 18
    .line 19
    instance-of v1, v0, Lekv;

    .line 20
    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    sget-object v1, Lgfh;->a:Llph;

    .line 24
    .line 25
    invoke-virtual {v1}, Llpf;->l()Lloq;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    const-string v2, "cacheSettings"

    .line 30
    .line 31
    const/16 v3, 0x35

    .line 32
    .line 33
    const-string v4, "com/google/android/apps/miphone/aiai/settings/impl/OverallSettingsImpl"

    .line 34
    .line 35
    const-string v5, "OverallSettingsImpl.java"

    .line 36
    .line 37
    invoke-interface {v1, v4, v2, v3, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    check-cast v1, Llpe;

    .line 42
    .line 43
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    const-string v3, "Caching settings into %s"

    .line 52
    .line 53
    invoke-interface {v1, v3, v2}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    check-cast v0, Lekv;

    .line 57
    .line 58
    invoke-virtual {v0, p1}, Lekv;->f(Landroid/content/SharedPreferences;)V

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_1
    return-void
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method

.method public final onSharedPreferenceChanged(Landroid/content/SharedPreferences;Ljava/lang/String;)V
    .locals 4

    .line 1
    sget-object p2, Lgfh;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {p2}, Llpf;->l()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    const-string v0, "onSharedPreferenceChanged"

    .line 8
    .line 9
    const/16 v1, 0x2e

    .line 10
    .line 11
    const-string v2, "com/google/android/apps/miphone/aiai/settings/impl/OverallSettingsImpl"

    .line 12
    .line 13
    const-string v3, "OverallSettingsImpl.java"

    .line 14
    .line 15
    invoke-interface {p2, v2, v0, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    check-cast p2, Llpe;

    .line 20
    .line 21
    const-string v0, "Updating cached prefs."

    .line 22
    .line 23
    invoke-interface {p2, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, p1}, Lgfh;->a(Landroid/content/SharedPreferences;)V

    .line 27
    .line 28
    .line 29
    return-void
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
