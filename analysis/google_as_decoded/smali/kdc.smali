.class public final synthetic Lkdc;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lkdk;


# instance fields
.field public final synthetic a:Lkdd;


# direct methods
.method public synthetic constructor <init>(Lkdd;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lkdc;->a:Lkdd;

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
.method public final a(Licq;)V
    .locals 2

    .line 1
    iget-object p0, p0, Lkdc;->a:Lkdd;

    .line 2
    .line 3
    invoke-virtual {p0}, Lkcz;->b()Lkfm;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const-string p0, "SurveyMultiSelectFrag"

    .line 10
    .line 11
    const-string p1, "Activity was null, finishing or destroyed while attempting to navigate to the next page. Likely the user rotated the device before the Runnable executed."

    .line 12
    .line 13
    invoke-static {p0, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    invoke-virtual {p1}, Licq;->d()Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_1

    .line 22
    .line 23
    const/4 p0, 0x0

    .line 24
    invoke-interface {v0, p0}, Lkfm;->ax(Z)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :cond_1
    iput-object p1, p0, Lkdd;->ae:Licq;

    .line 29
    .line 30
    iget-object p1, p0, Lkdd;->d:Lkbq;

    .line 31
    .line 32
    invoke-virtual {p1}, Lkbq;->a()V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, Lkdd;->az()Z

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    invoke-interface {v0, p1, p0}, Lkfm;->aw(ZLac;)V

    .line 40
    .line 41
    .line 42
    return-void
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
