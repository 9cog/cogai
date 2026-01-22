.class public final Lfmk;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lfmj;


# static fields
.field private static final a:Llph;


# instance fields
.field private final b:Landroid/content/Context;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lfle;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lfmk;->a:Llph;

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

.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lfmk;->b:Landroid/content/Context;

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
.method public final a()Z
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    iget-object p0, p0, Lfmk;->b:Landroid/content/Context;

    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    const-string v1, "multi_cb"

    .line 9
    .line 10
    invoke-static {p0, v1}, Landroid/provider/Settings$Global;->getInt(Landroid/content/ContentResolver;Ljava/lang/String;)I

    .line 11
    .line 12
    .line 13
    move-result p0
    :try_end_0
    .catch Landroid/provider/Settings$SettingNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 14
    const/4 v1, 0x1

    .line 15
    if-ne p0, v1, :cond_0

    .line 16
    .line 17
    return v1

    .line 18
    :cond_0
    return v0

    .line 19
    :catch_0
    sget-object p0, Lfmk;->a:Llph;

    .line 20
    .line 21
    invoke-virtual {p0}, Llpf;->l()Lloq;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    const-string v1, "isOptedIn"

    .line 26
    .line 27
    const/16 v2, 0x1b

    .line 28
    .line 29
    const-string v3, "com/google/android/apps/miphone/aiai/logging/impl/GlobalUsageReportingOptedInStateImpl"

    .line 30
    .line 31
    const-string v4, "GlobalUsageReportingOptedInStateImpl.java"

    .line 32
    .line 33
    invoke-interface {p0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    check-cast p0, Llpe;

    .line 38
    .line 39
    const-string v1, "Consent value not found"

    .line 40
    .line 41
    invoke-interface {p0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    return v0
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method
