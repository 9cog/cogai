.class public final synthetic Ldjr;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lyb;


# instance fields
.field public final synthetic a:Ldju;

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Ldju;I)V
    .locals 0

    .line 1
    iput p2, p0, Ldjr;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Ldjr;->a:Ldju;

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
.method public final a(Landroid/view/View;)Z
    .locals 2

    .line 1
    iget p1, p0, Ldjr;->b:I

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-eqz p1, :cond_1

    .line 5
    .line 6
    if-eq p1, v0, :cond_0

    .line 7
    .line 8
    iget-object p0, p0, Ldjr;->a:Ldju;

    .line 9
    .line 10
    iget-object p1, p0, Ldju;->a:Landroid/widget/CheckBox;

    .line 11
    .line 12
    invoke-virtual {p1}, Landroid/widget/CheckBox;->isChecked()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    xor-int/2addr v1, v0

    .line 17
    invoke-virtual {p1, v1}, Landroid/widget/CheckBox;->setChecked(Z)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Ldju;->b()V

    .line 21
    .line 22
    .line 23
    return v0

    .line 24
    :cond_0
    iget-object p0, p0, Ldjr;->a:Ldju;

    .line 25
    .line 26
    invoke-virtual {p0, v0}, Ldju;->a(Z)V

    .line 27
    .line 28
    .line 29
    return v0

    .line 30
    :cond_1
    iget-object p0, p0, Ldjr;->a:Ldju;

    .line 31
    .line 32
    const/4 p1, 0x0

    .line 33
    invoke-virtual {p0, p1}, Ldju;->a(Z)V

    .line 34
    .line 35
    .line 36
    return v0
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
