.class public final Ln6/z$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ln6/z$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ln6/z;->e(Landroid/app/Activity;Ly7/l;Ln6/z$b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:Ln6/z;

.field final synthetic b:Ln6/z$b;


# direct methods
.method constructor <init>(Ln6/z;Ln6/z$b;)V
    .locals 0

    iput-object p1, p0, Ln6/z$c;->a:Ln6/z;

    iput-object p2, p0, Ln6/z$c;->b:Ln6/z$b;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    iget-object v0, p0, Ln6/z$c;->a:Ln6/z;

    const/4 v1, 0x0

    invoke-static {v0, v1}, Ln6/z;->b(Ln6/z;Z)V

    iget-object v0, p0, Ln6/z$c;->a:Ln6/z;

    const/4 v1, 0x0

    invoke-static {v0, v1}, Ln6/z;->a(Ln6/z;Lf7/p;)V

    iget-object v0, p0, Ln6/z$c;->b:Ln6/z$b;

    invoke-interface {v0, p1, p2}, Ln6/z$b;->a(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method
