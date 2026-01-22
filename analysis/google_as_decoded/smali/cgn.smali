.class public final synthetic Lcgn;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/google/android/apps/miphone/aiai/captions/chip/CaptionsActivationBoostService;

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/apps/miphone/aiai/captions/chip/CaptionsActivationBoostService;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcgn;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcgn;->a:Lcom/google/android/apps/miphone/aiai/captions/chip/CaptionsActivationBoostService;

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
    .locals 2

    .line 1
    iget p1, p0, Lcgn;->b:I

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcgn;->a:Lcom/google/android/apps/miphone/aiai/captions/chip/CaptionsActivationBoostService;

    .line 6
    .line 7
    iget-object p1, p0, Lcom/google/android/apps/miphone/aiai/captions/chip/CaptionsActivationBoostService;->b:Lcot;

    .line 8
    .line 9
    invoke-interface {p1}, Lcot;->j()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/captions/chip/CaptionsActivationBoostService;->d()V

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, Lcom/google/android/apps/miphone/aiai/captions/chip/CaptionsActivationBoostService;->e:Lcnt;

    .line 16
    .line 17
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/captions/chip/CaptionsActivationBoostService;->a:Ljava/lang/String;

    .line 18
    .line 19
    invoke-interface {p1, p0}, Lcnt;->C(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    iget-object p0, p0, Lcgn;->a:Lcom/google/android/apps/miphone/aiai/captions/chip/CaptionsActivationBoostService;

    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/captions/chip/CaptionsActivationBoostService;->d()V

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, Lcom/google/android/apps/miphone/aiai/captions/chip/CaptionsActivationBoostService;->f:Lj$/util/Optional;

    .line 29
    .line 30
    new-instance v0, Lcgo;

    .line 31
    .line 32
    const/4 v1, 0x0

    .line 33
    invoke-direct {v0, v1}, Lcgo;-><init>(I)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1, v0}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 37
    .line 38
    .line 39
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/captions/chip/CaptionsActivationBoostService;->e:Lcnt;

    .line 40
    .line 41
    invoke-interface {p0}, Lcnt;->s()V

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
