.class public final synthetic La1/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements La1/d$c;


# instance fields
.field public final synthetic a:Landroid/view/View;


# direct methods
.method public synthetic constructor <init>(Landroid/view/View;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, La1/c;->a:Landroid/view/View;

    return-void
.end method


# virtual methods
.method public final a(La1/e;ILandroid/os/Bundle;)Z
    .locals 1

    iget-object v0, p0, La1/c;->a:Landroid/view/View;

    invoke-static {v0, p1, p2, p3}, La1/d;->a(Landroid/view/View;La1/e;ILandroid/os/Bundle;)Z

    move-result p1

    return p1
.end method
