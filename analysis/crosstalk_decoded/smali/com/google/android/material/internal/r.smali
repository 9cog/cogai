.class public final synthetic Lcom/google/android/material/internal/r;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Landroid/view/View;

.field public final synthetic f:Z


# direct methods
.method public synthetic constructor <init>(Landroid/view/View;Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/android/material/internal/r;->e:Landroid/view/View;

    iput-boolean p2, p0, Lcom/google/android/material/internal/r;->f:Z

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Lcom/google/android/material/internal/r;->e:Landroid/view/View;

    iget-boolean v1, p0, Lcom/google/android/material/internal/r;->f:Z

    invoke-static {v0, v1}, Lcom/google/android/material/internal/s;->a(Landroid/view/View;Z)V

    return-void
.end method
