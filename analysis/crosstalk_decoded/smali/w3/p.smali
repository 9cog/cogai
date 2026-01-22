.class final Lw3/p;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lw3/h;


# instance fields
.field final synthetic a:Lw3/i;


# direct methods
.method constructor <init>(Lw3/t;Lw3/i;)V
    .locals 0

    iput-object p2, p0, Lw3/p;->a:Lw3/i;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final bridge synthetic a(Ljava/lang/Object;)V
    .locals 0

    check-cast p1, Ljava/lang/Void;

    iget-object p1, p0, Lw3/p;->a:Lw3/i;

    invoke-interface {p1}, Lw3/i;->b()V

    return-void
.end method
