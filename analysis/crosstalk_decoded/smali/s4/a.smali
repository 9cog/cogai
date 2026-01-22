.class public final synthetic Ls4/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lx0/t;


# instance fields
.field public final synthetic a:Lcom/google/android/material/sidesheet/SideSheetBehavior;

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/material/sidesheet/SideSheetBehavior;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ls4/a;->a:Lcom/google/android/material/sidesheet/SideSheetBehavior;

    iput p2, p0, Ls4/a;->b:I

    return-void
.end method


# virtual methods
.method public final a(Landroid/view/View;Lx0/t$a;)Z
    .locals 2

    iget-object v0, p0, Ls4/a;->a:Lcom/google/android/material/sidesheet/SideSheetBehavior;

    iget v1, p0, Ls4/a;->b:I

    invoke-static {v0, v1, p1, p2}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->E(Lcom/google/android/material/sidesheet/SideSheetBehavior;ILandroid/view/View;Lx0/t$a;)Z

    move-result p1

    return p1
.end method
