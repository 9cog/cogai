.class public final synthetic Ldnx;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Ldod;

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Ldod;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ldnx;->a:Ldod;

    .line 5
    .line 6
    iput p2, p0, Ldnx;->b:I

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
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Ldnx;->a:Ldod;

    .line 2
    .line 3
    iget-object v1, v0, Ldod;->c:Landroid/view/ViewGroup;

    .line 4
    .line 5
    if-eqz v1, :cond_1

    .line 6
    .line 7
    iget p0, p0, Ldnx;->b:I

    .line 8
    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Ldod;->u()V

    .line 12
    .line 13
    .line 14
    :cond_0
    iget-object p0, v0, Ldod;->c:Landroid/view/ViewGroup;

    .line 15
    .line 16
    invoke-static {p0}, Ldod;->p(Landroid/view/ViewGroup;)Landroid/widget/ImageButton;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    iget-boolean v1, v0, Ldod;->b:Z

    .line 21
    .line 22
    xor-int/lit8 v1, v1, 0x1

    .line 23
    .line 24
    invoke-virtual {v0, p0, v1}, Ldod;->C(Landroid/widget/ImageButton;Z)V

    .line 25
    .line 26
    .line 27
    :cond_1
    return-void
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
