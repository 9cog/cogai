.class public final synthetic Lkex;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lkfe;


# instance fields
.field public final synthetic a:Lkey;


# direct methods
.method public synthetic constructor <init>(Lkey;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lkex;->a:Lkey;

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
.method public final a(Loa;)V
    .locals 2

    .line 1
    iget-object p0, p0, Lkex;->a:Lkey;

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
    const-string p0, "SurveyMultiChoiceFrag"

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
    iget v1, p1, Loa;->b:I

    .line 18
    .line 19
    iput v1, p0, Lkey;->aj:I

    .line 20
    .line 21
    iget-object v1, p1, Loa;->c:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v1, Ljava/lang/String;

    .line 24
    .line 25
    iput-object v1, p0, Lkey;->d:Ljava/lang/String;

    .line 26
    .line 27
    iget v1, p1, Loa;->a:I

    .line 28
    .line 29
    iput v1, p0, Lkey;->ae:I

    .line 30
    .line 31
    iget p0, p1, Loa;->b:I

    .line 32
    .line 33
    const/4 p1, 0x4

    .line 34
    if-ne p0, p1, :cond_1

    .line 35
    .line 36
    const/4 p0, 0x1

    .line 37
    invoke-interface {v0, p0}, Lkfm;->ax(Z)V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :cond_1
    invoke-interface {v0}, Lkfm;->p()V

    .line 42
    .line 43
    .line 44
    return-void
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
