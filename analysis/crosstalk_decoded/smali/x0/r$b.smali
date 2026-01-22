.class Lx0/r$b;
.super Lx0/r$a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lx0/r;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = "b"
.end annotation


# direct methods
.method constructor <init>(Lx0/r;)V
    .locals 0

    invoke-direct {p0, p1}, Lx0/r$a;-><init>(Lx0/r;)V

    return-void
.end method


# virtual methods
.method public addExtraDataToAccessibilityNodeInfo(ILandroid/view/accessibility/AccessibilityNodeInfo;Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 1

    iget-object v0, p0, Lx0/r$a;->a:Lx0/r;

    invoke-static {p2}, Lx0/n;->J0(Landroid/view/accessibility/AccessibilityNodeInfo;)Lx0/n;

    move-result-object p2

    invoke-virtual {v0, p1, p2, p3, p4}, Lx0/r;->a(ILx0/n;Ljava/lang/String;Landroid/os/Bundle;)V

    return-void
.end method
