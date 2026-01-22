.class public final synthetic Ldip;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Ldip;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Ldip;->a:Ljava/lang/Object;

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
.method public final onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    iget p1, p0, Ldip;->b:I

    .line 2
    .line 3
    if-eqz p1, :cond_1

    .line 4
    .line 5
    iget-object p0, p0, Ldip;->a:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p0, Ldit;

    .line 8
    .line 9
    iget-object p0, p0, Ldit;->j:Ldin;

    .line 10
    .line 11
    iget p1, p0, Ldin;->d:I

    .line 12
    .line 13
    const/4 v0, -0x1

    .line 14
    if-ne p1, v0, :cond_0

    .line 15
    .line 16
    sget-object p0, Ldit;->a:Llph;

    .line 17
    .line 18
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    check-cast p0, Llpe;

    .line 23
    .line 24
    const-string p1, "updateDisplayId"

    .line 25
    .line 26
    const/16 v0, 0x44e

    .line 27
    .line 28
    const-string v1, "com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner"

    .line 29
    .line 30
    const-string v2, "AbstractCaptionOverlayLifecycleOwner.java"

    .line 31
    .line 32
    invoke-interface {p0, v1, p1, v0, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    check-cast p0, Llpe;

    .line 37
    .line 38
    const-string p1, "updateDisplayId(): only default display is available"

    .line 39
    .line 40
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_0
    iget-object p0, p0, Ldin;->b:Ldil;

    .line 45
    .line 46
    invoke-interface {p0, p1}, Ldil;->j(I)V

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :cond_1
    iget-object p0, p0, Ldip;->a:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast p0, Ldis;

    .line 53
    .line 54
    const/4 p1, 0x1

    .line 55
    invoke-virtual {p0, p1}, Ldis;->d(Z)V

    .line 56
    .line 57
    .line 58
    return-void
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
