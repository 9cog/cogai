.class public final Lelc;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lmaa;


# instance fields
.field final synthetic a:I

.field final synthetic b:Lelh;


# direct methods
.method public constructor <init>(ILelh;)V
    .locals 0

    .line 1
    iput p1, p0, Lelc;->a:I

    .line 2
    .line 3
    iput-object p2, p0, Lelc;->b:Lelh;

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
    iget v0, p0, Lelc;->a:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iget-object p0, p0, Lelc;->b:Lelh;

    .line 5
    .line 6
    invoke-static {v0, v1, p0}, Lcom/google/android/apps/miphone/aiai/common/settings/service/ClearDataService;->d(IZLelh;)V

    .line 7
    .line 8
    .line 9
    sget-object p0, Lcom/google/android/apps/miphone/aiai/common/settings/service/ClearDataService;->a:Llph;

    .line 10
    .line 11
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v3, "onFailure"

    .line 16
    .line 17
    const/16 v4, 0x78

    .line 18
    .line 19
    const-string v1, "Could not get result of clear data request"

    .line 20
    .line 21
    const-string v2, "com/google/android/apps/miphone/aiai/common/settings/service/ClearDataService$2"

    .line 22
    .line 23
    const-string v5, "ClearDataService.java"

    .line 24
    .line 25
    move-object v6, p1

    .line 26
    invoke-static/range {v0 .. v6}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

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
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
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

.method public final bridge synthetic b(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    :goto_0
    iget v0, p0, Lelc;->a:I

    .line 12
    .line 13
    iget-object p0, p0, Lelc;->b:Lelh;

    .line 14
    .line 15
    invoke-static {v0, p1, p0}, Lcom/google/android/apps/miphone/aiai/common/settings/service/ClearDataService;->d(IZLelh;)V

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
