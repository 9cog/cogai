.class public final synthetic Lf2/a0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/location/OnNmeaMessageListener;


# instance fields
.field public final synthetic a:Lf2/b0;


# direct methods
.method public synthetic constructor <init>(Lf2/b0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lf2/a0;->a:Lf2/b0;

    return-void
.end method


# virtual methods
.method public final onNmeaMessage(Ljava/lang/String;J)V
    .locals 1

    iget-object v0, p0, Lf2/a0;->a:Lf2/b0;

    invoke-static {v0, p1, p2, p3}, Lf2/b0;->a(Lf2/b0;Ljava/lang/String;J)V

    return-void
.end method
